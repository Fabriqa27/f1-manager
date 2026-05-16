package io.github.fabriqa27.f1manager;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;

public class GestorReportes {

    private static Path directorioSalida = Path.of(".");

    /**
     * Fija el directorio donde se generan los reportes CSV.
     *
     * @param directorio ruta del directorio; si es {@code null}, se usa el directorio actual
     */
    public static void setDirectorioSalida(Path directorio) {
        directorioSalida = directorio != null ? directorio : Path.of(".");
    }

    public static Path getDirectorioSalida() {
        return directorioSalida;
    }

    public static void generarReporteEquipos(ArrayList<Equipo> equipos) {
        Path archivo = directorioSalida.resolve("equipos.csv");
        try (var writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write("ID,Nombre,Performance,Presupuesto\n");
            for (int i = 0; i < equipos.size(); i++) {
                Equipo e = equipos.get(i);
                writer.write(e.getId() + "," + e.getNombre() + "," + e.getPerformance() + ","
                        + (int) e.getPresupuesto() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error escribiendo archivo: " + e.getMessage());
        }
    }

    public static void generarReporteCorredores(ArrayList<Equipo> equipos) {
        Path archivo = directorioSalida.resolve("corredores.csv");
        try (var writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            writer.write("ID,Nombre,Numero,Habilidad,Experiencia,Equipo\n");
            for (Equipo equipo : equipos) {
                for (Corredor c : equipo.getCorredores()) {
                    writer.write(c.getId() + "," + c.getNombre() + "," + c.getNumero() + ","
                            + c.getHabilidad() + "," + c.getExperiencia() + "," + c.getEquipoId() + "\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Algo falló: " + e.getMessage());
        }
    }

    public static void generarReporteCarrera(Carrera carrera) {
        Path archivo = directorioSalida.resolve("carreras.csv");
        try {
            boolean archivoNuevo = !Files.exists(archivo) || Files.size(archivo) == 0;
            try (var writer = Files.newBufferedWriter(archivo, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
                if (archivoNuevo) {
                    writer.write("Carrera,Vueltas,Distancia,Equipo Ganador,Corredor Ganador,Tiempo Total\n");
                }
                if (carrera.getResultados().size() > 0) {
                    Carrera.ResultadoCarrera ganador = carrera.getResultados().get(0);
                    writer.write(carrera.getNombre() + "," + carrera.getVueltas() + ","
                            + (int) carrera.getDistanciaTotal() + "," + ganador.equipo + ","
                            + ganador.corredor + "," + String.format("%.2f", ganador.tiempoTotal) + "\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
