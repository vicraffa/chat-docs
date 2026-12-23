package com.chatdocs.terminal;

import com.chatdocs.rag.ComparadorDeFrases;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;

/** Etapa 1: você digita uma pergunta e vê quais frases têm o significado mais próximo. */
@Component
@ConditionalOnBooleanProperty(name = "chatdocs.terminal", matchIfMissing = true)
class TerminalDeComparacao implements CommandLineRunner {

    static final List<String> FRASES = List.of(
            "Todo funcionário tem direito a 30 dias de descanso remunerado por ano.",
            "O reembolso de viagens deve ser pedido em até 10 dias, com as notas fiscais.",
            "O vale-refeição é depositado no primeiro dia útil do mês.",
            "Para trocar a senha do computador, abra um chamado para o suporte de TI.",
            "O trabalho remoto é permitido até três vezes por semana.",
            "A cafeteria do térreo serve bolo de cenoura às sextas-feiras.");

    private final ComparadorDeFrases comparador;

    TerminalDeComparacao(ComparadorDeFrases comparador) {
        this.comparador = comparador;
    }

    @Override
    public void run(String... args) {
        System.out.println("\nFrases da empresa fictícia:");
        FRASES.forEach(frase -> System.out.println("  - " + frase));
        System.out.println("\nDigite uma pergunta e compare os significados. Enter sem texto encerra.");

        var console = System.console();
        var entrada = console != null
                ? new Scanner(console.reader())
                : new Scanner(System.in, StandardCharsets.UTF_8);
        while (true) {
            System.out.print("\nPergunta: ");
            var pergunta = entrada.hasNextLine() ? entrada.nextLine().strip() : "";
            if (pergunta.isEmpty()) {
                return;
            }
            try {
                for (var r : comparador.comparar(pergunta, FRASES)) {
                    System.out.printf("  %.3f  %s%n", r.similaridade(), r.frase());
                }
            } catch (ResourceAccessException e) {
                System.out.println("  Não consegui falar com o Ollama. Rode \"docker compose up -d\" e tente de novo.");
            }
        }
    }
}
