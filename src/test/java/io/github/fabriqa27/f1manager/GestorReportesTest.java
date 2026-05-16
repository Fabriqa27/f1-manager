package io.github.fabriqa27.f1manager;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class GestorReportesTest {

    private Path originalSalida;

    @BeforeEach
    void guardarDirectorio() {
        originalSalida = GestorReportes.getDirectorioSalida();
    }

    @AfterEach
    void restaurarDirectorio() {
        GestorReportes.setDirectorioSalida(originalSalida);
    }

    @Test
    void generaCsvEquiposCorredoresYCarrera(@TempDir Path tempDir) throws Exception {
        GestorReportes.setDirectorioSalida(tempDir);

        ArrayList<Equipo> equipos = new ArrayList<>();
        Equipo e1 = new Equipo("Ferrari", 9, 1_500_000);
        Equipo e2 = new Equipo("Red Bull", 10, 2_000_000);
        equipos.add(e1);
        equipos.add(e2);

        GestorReportes.generarReporteEquipos(equipos);

        Corredor c1 = new Corredor("Charles Leclerc", 16, 9, 8);
        Corredor c2 = new Corredor("Carlos Sainz", 55, 8, 7);
        Corredor c3 = new Corredor("Max Verstappen", 33, 10, 9);
        e1.agregarCorredor(c1);
        e1.agregarCorredor(c2);
        e2.agregarCorredor(c3);
        e1.asignarCorredorPrincipal("Charles Leclerc");
        e2.asignarCorredorPrincipal("Max Verstappen");

        GestorReportes.generarReporteCorredores(equipos);

        Carrera carrera = new Carrera("GP Italia", 10);
        carrera.simular(equipos);
        GestorReportes.generarReporteCarrera(carrera);

        String equiposCsv = Files.readString(tempDir.resolve("equipos.csv"));
        assertTrue(equiposCsv.contains("Ferrari"));
        assertTrue(equiposCsv.contains("Red Bull"));

        String corredoresCsv = Files.readString(tempDir.resolve("corredores.csv"));
        assertTrue(corredoresCsv.contains("Charles Leclerc"));
        assertTrue(corredoresCsv.contains("Max Verstappen"));

        String carrerasCsv = Files.readString(tempDir.resolve("carreras.csv"));
        assertTrue(carrerasCsv.contains("GP Italia"));
        assertTrue(carrerasCsv.contains("Equipo Ganador"));
    }
}
