package io.github.fabriqa27.f1manager;

import java.util.ArrayList;

public class Equipo {
    private final String id;
    private final String nombre;
    private final int performance;
    private final double presupuesto;
    private final ArrayList<Corredor> corredores;
    private Corredor corredorPrincipal;
    private static int contador = 1;

    public Equipo(String nombre, int performance, double presupuesto) {
        this.id = "EQP-" + String.format("%05d", contador);
        contador++;
        this.nombre = nombre;
        this.performance = performance;
        this.presupuesto = presupuesto;
        this.corredores = new ArrayList<>();
    }

    public boolean agregarCorredor(Corredor corredor) {
        if (corredores.size() < 2) {
            corredores.add(corredor);
            corredor.setEquipoId(this.id);
            return true;
        }
        return false;
    }

    public boolean asignarCorredorPrincipal(String nombreCorredor) {
        for (int i = 0; i < corredores.size(); i++) {
            if (corredores.get(i).getNombre().equals(nombreCorredor)) {
                this.corredorPrincipal = corredores.get(i);
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPerformance() {
        return performance;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public ArrayList<Corredor> getCorredores() {
        return corredores;
    }

    public Corredor getCorredorPrincipal() {
        return corredorPrincipal;
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}
