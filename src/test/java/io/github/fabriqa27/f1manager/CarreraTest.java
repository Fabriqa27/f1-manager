package io.github.fabriqa27.f1manager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

class CarreraTest {

    @Test
    void simular_ordenaPorMejorTiempo() {
        Equipo lento = new Equipo("Lento", 1, 100_000);
        lento.agregarCorredor(new Corredor("A", 1, 1, 1));
        lento.asignarCorredorPrincipal("A");

        Equipo rapido = new Equipo("Rapido", 10, 100_000);
        rapido.agregarCorredor(new Corredor("B", 2, 10, 10));
        rapido.asignarCorredorPrincipal("B");

        ArrayList<Equipo> equipos = new ArrayList<>();
        equipos.add(lento);
        equipos.add(rapido);

        Carrera carrera = new Carrera("GP Test", 5);
        carrera.simular(equipos);

        assertEquals(2, carrera.getResultados().size());
        assertEquals("Rapido", carrera.getResultados().get(0).equipo);
        assertTrue(carrera.generarPodio().contains("Rapido"));
    }

    @Test
    void getDistanciaTotal_kmPorVuelta() {
        Carrera c = new Carrera("X", 4);
        assertEquals(60.0, c.getDistanciaTotal(), 1e-9);
    }
}
