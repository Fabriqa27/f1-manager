package io.github.fabriqa27.f1manager;

public class Corredor {
    private final String id;
    private final String nombre;
    private final int numero;
    private final int habilidad;
    private final int experiencia;
    private String equipoId;
    private static int cont = 1;

    public Corredor(String nombre, int numero, int habilidad, int experiencia) {
        this.id = "DR-" + String.format("%05d", cont);
        cont++;
        this.nombre = nombre;
        this.numero = numero;
        this.habilidad = habilidad;
        this.experiencia = experiencia;
    }

    public double calcularVelocidad(int performanceEquipo) {
        double coef = (habilidad * 0.20) + (experiencia * 0.25) + (performanceEquipo * 0.55);
        double velocidad = 200 * coef;

        if (habilidad == 10) {
            velocidad = velocidad * 1.05;
        }
        if (experiencia < 3) {
            velocidad = velocidad * 0.90;
        }

        return velocidad;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public int getHabilidad() {
        return habilidad;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public String getEquipoId() {
        return equipoId;
    }

    public void setEquipoId(String equipoId) {
        this.equipoId = equipoId;
    }

    @Override
    public String toString() {
        return nombre + " (#" + numero + ")";
    }
}
