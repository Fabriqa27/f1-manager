package io.github.fabriqa27.f1manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CorredorTest {

    @Test
    void calcularVelocidad_bonusHabilidad10() {
        Corredor c = new Corredor("Piloto", 1, 10, 5);
        double v = c.calcularVelocidad(5);
        double sinBonus = 200 * ((10 * 0.20) + (5 * 0.25) + (5 * 0.55));
        assertEquals(sinBonus * 1.05, v, 1e-9);
    }

    @Test
    void calcularVelocidad_penalExperienciaBaja() {
        Corredor c = new Corredor("Piloto", 2, 5, 2);
        double v = c.calcularVelocidad(5);
        double base = 200 * ((5 * 0.20) + (2 * 0.25) + (5 * 0.55));
        assertEquals(base * 0.90, v, 1e-9);
    }

    @Test
    void toString_incluyeNombreYNumero() {
        Corredor c = new Corredor("Charles", 16, 9, 8);
        assertTrue(c.toString().contains("Charles"));
        assertTrue(c.toString().contains("16"));
    }
}
