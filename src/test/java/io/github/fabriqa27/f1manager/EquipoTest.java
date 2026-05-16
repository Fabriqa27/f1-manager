package io.github.fabriqa27.f1manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EquipoTest {

    @Test
    void agregarCorredor_hastaDos() {
        Equipo e = new Equipo("Ferrari", 8, 1_000_000);
        assertTrue(e.agregarCorredor(new Corredor("A", 1, 5, 5)));
        assertTrue(e.agregarCorredor(new Corredor("B", 2, 5, 5)));
        assertFalse(e.agregarCorredor(new Corredor("C", 3, 5, 5)));
        assertEquals(2, e.getCorredores().size());
    }

    @Test
    void asignarCorredorPrincipal_porNombre() {
        Equipo e = new Equipo("Red Bull", 10, 2_000_000);
        Corredor max = new Corredor("Max", 33, 10, 9);
        e.agregarCorredor(max);
        assertTrue(e.asignarCorredorPrincipal("Max"));
        assertSame(max, e.getCorredorPrincipal());
    }

    @Test
    void agregarCorredor_asignaEquipoId() {
        Equipo e = new Equipo("McLaren", 7, 500_000);
        Corredor c = new Corredor("Lando", 4, 8, 7);
        e.agregarCorredor(c);
        assertEquals(e.getId(), c.getEquipoId());
    }
}
