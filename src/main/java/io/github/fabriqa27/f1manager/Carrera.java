package io.github.fabriqa27.f1manager;

import java.util.ArrayList;

public class Carrera {
    private final String nombre;
    private final int vueltas;
    private final ArrayList<ResultadoCarrera> resultados;

    public Carrera(String nombre, int vueltas) {
        this.nombre = nombre;
        this.vueltas = vueltas;
        this.resultados = new ArrayList<>();
    }

    public void simular(ArrayList<Equipo> equipos) {
        resultados.clear();

        for (Equipo equipo : equipos) {
            Corredor corredor = equipo.getCorredorPrincipal();
            if (corredor != null) {
                double velocidad = corredor.calcularVelocidad(equipo.getPerformance());
                double tiempoPorVuelta = 15.0 / velocidad;
                double tiempoTotal = tiempoPorVuelta * vueltas;

                ResultadoCarrera resultado = new ResultadoCarrera();
                resultado.equipo = equipo.getNombre();
                resultado.corredor = corredor.getNombre();
                resultado.experiencia = corredor.getExperiencia();
                resultado.tiempoTotal = tiempoTotal;

                resultados.add(resultado);
            }
        }

        for (int i = 0; i < resultados.size() - 1; i++) {
            for (int j = i + 1; j < resultados.size(); j++) {
                ResultadoCarrera r1 = resultados.get(i);
                ResultadoCarrera r2 = resultados.get(j);

                if (r1.tiempoTotal > r2.tiempoTotal) {
                    resultados.set(i, r2);
                    resultados.set(j, r1);
                } else if (r1.tiempoTotal == r2.tiempoTotal) {
                    if (r1.experiencia < r2.experiencia) {
                        resultados.set(i, r2);
                        resultados.set(j, r1);
                    }
                }
            }
        }
    }

    public String generarPodio() {
        String podio = "===== PODIO FINAL =====\n";
        podio += nombre + " - " + vueltas + " Vueltas\n";

        String[] pos = {"1º", "2º", "3º"};
        int max = Math.min(3, resultados.size());
        for (int i = 0; i < max; i++) {
            ResultadoCarrera r = resultados.get(i);
            podio += pos[i] + " " + r.equipo + " - " + r.corredor + "\n";
        }

        podio += "¡Gran Premio Finalizado!";
        return podio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVueltas() {
        return vueltas;
    }

    public double getDistanciaTotal() {
        return 15.0 * vueltas;
    }

    public ArrayList<ResultadoCarrera> getResultados() {
        return resultados;
    }

    public class ResultadoCarrera {
        public String equipo;
        public String corredor;
        public int experiencia;
        public double tiempoTotal;
    }
}
