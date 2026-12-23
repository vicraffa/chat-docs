package com.chatdocs.rag;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Component;

/** Ordena frases pela semelhança de significado com uma pergunta. É a ideia central da busca do RAG. */
@Component
public class ComparadorDeFrases {

    public record Resultado(String frase, double similaridade) {
    }

    private final EmbeddingModel modelo;

    public ComparadorDeFrases(EmbeddingModel modelo) {
        this.modelo = modelo;
    }

    /** Devolve todas as frases, da mais parecida com a pergunta para a menos parecida. */
    public List<Resultado> comparar(String pergunta, List<String> frases) {
        float[] vetorDaPergunta = modelo.embed(pergunta);
        List<float[]> vetoresDasFrases = modelo.embed(frases);

        var resultados = new ArrayList<Resultado>();
        for (int i = 0; i < frases.size(); i++) {
            double similaridade = Similaridade.cosseno(vetorDaPergunta, vetoresDasFrases.get(i));
            resultados.add(new Resultado(frases.get(i), similaridade));
        }
        resultados.sort(Comparator.comparingDouble(Resultado::similaridade).reversed());
        return resultados;
    }
}
