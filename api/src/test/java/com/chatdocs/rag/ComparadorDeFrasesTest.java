package com.chatdocs.rag;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** Usa o modelo de verdade. Sem o Ollama no ar, estes testes são pulados. */
@SpringBootTest(properties = "chatdocs.terminal=false")
class ComparadorDeFrasesTest {

    private static final String FERIAS = "Todo funcionário tem direito a 30 dias de descanso remunerado por ano.";
    private static final String BOLO = "A cafeteria do térreo serve bolo de cenoura às sextas-feiras.";

    @Autowired
    ComparadorDeFrases comparador;

    @BeforeAll
    static void exigeOllama() {
        boolean noAr;
        try (var conexao = new Socket()) {
            conexao.connect(new InetSocketAddress("localhost", 11434), 1000);
            noAr = true;
        } catch (Exception e) {
            noAr = false;
        }
        assumeTrue(noAr, "Ollama fora do ar: rode docker compose up -d");
    }

    @Test
    void encontraPeloSignificadoSemPalavrasEmComum() {
        var resultados = comparador.comparar("Quando posso tirar férias?", List.of(BOLO, FERIAS));

        assertThat(resultados).extracting(ComparadorDeFrases.Resultado::frase).containsExactly(FERIAS, BOLO);
    }

    @Test
    void funcionaEntreIdiomas() {
        var resultados = comparador.comparar("How many vacation days do I get?", List.of(BOLO, FERIAS));

        assertThat(resultados.getFirst().frase()).isEqualTo(FERIAS);
    }
}
