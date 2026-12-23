package com.chatdocs.rag;

/** Mede o quanto dois embeddings apontam para a mesma direção. */
public final class Similaridade {

    private Similaridade() {
    }

    /**
     * Similaridade de cosseno: 1 é a mesma direção (mesmo assunto), 0 é nenhuma relação e -1 é a direção
     * oposta. Olha só a direção dos vetores, não o tamanho deles.
     */
    public static double cosseno(float[] a, float[] b) {
        if (a.length != b.length) {
            throw new IllegalArgumentException(
                    "Os vetores têm tamanhos diferentes: " + a.length + " e " + b.length);
        }
        double produto = 0;
        double quadradosDeA = 0;
        double quadradosDeB = 0;
        for (int i = 0; i < a.length; i++) {
            produto += a[i] * b[i];
            quadradosDeA += a[i] * a[i];
            quadradosDeB += b[i] * b[i];
        }
        if (quadradosDeA == 0 || quadradosDeB == 0) {
            throw new IllegalArgumentException("Um vetor só com zeros não tem direção para comparar.");
        }
        return produto / (Math.sqrt(quadradosDeA) * Math.sqrt(quadradosDeB));
    }
}
