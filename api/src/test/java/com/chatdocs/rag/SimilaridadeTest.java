package com.chatdocs.rag;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.Test;

class SimilaridadeTest {

    @Test
    void mesmaDirecaoValeUmMesmoComTamanhosDiferentes() {
        assertThat(cosseno(new float[] {1, 2}, new float[] {10, 20})).isEqualTo(1, within(1e-6));
    }

    @Test
    void vetoresPerpendicularesValemZero() {
        assertThat(cosseno(new float[] {1, 0}, new float[] {0, 5})).isEqualTo(0, within(1e-6));
    }

    @Test
    void direcoesOpostasValemMenosUm() {
        assertThat(cosseno(new float[] {1, 2}, new float[] {-1, -2})).isEqualTo(-1, within(1e-6));
    }

    /** A mesma conta feita passo a passo no PDF da etapa 1. */
    @Test
    void contaDoPdf() {
        assertThat(cosseno(new float[] {3, 4}, new float[] {4, 3})).isEqualTo(0.96, within(1e-6));
    }

    @Test
    void recusaVetoresQueNaoDaParaComparar() {
        assertThatIllegalArgumentException().isThrownBy(() -> cosseno(new float[] {1}, new float[] {1, 2}));
        assertThatIllegalArgumentException().isThrownBy(() -> cosseno(new float[] {0, 0}, new float[] {1, 2}));
    }

    private static double cosseno(float[] a, float[] b) {
        return Similaridade.cosseno(a, b);
    }
}
