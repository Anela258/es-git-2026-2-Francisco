package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CaixaTest {
    private static final double TOLERANCIA = 0.001;

    @Test
    void caixaNovoTemTotalZero() {
        Caixa caixa = new Caixa();

        assertEquals(0.0, caixa.getTotal(), TOLERANCIA);
    }

    @Test
    void registrarValoresSomaAoTotal() {
        Caixa caixa = new Caixa();

        caixa.registrar(2.0);
        caixa.registrar(0.5);

        assertEquals(2.5, caixa.getTotal(), TOLERANCIA);
    }
}