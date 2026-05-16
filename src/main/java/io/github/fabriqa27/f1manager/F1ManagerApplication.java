package io.github.fabriqa27.f1manager;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Punto de entrada y flujo de la aplicación (menú Swing).
 */
public class F1ManagerApplication {

    private final ArrayList<Equipo> equipos;
    private final ArrayList<Integer> numerosUsados;

    public F1ManagerApplication() {
        equipos = new ArrayList<>();
        numerosUsados = new ArrayList<>();
    }

    private String pedirTexto(String mensaje) {
        String input;
        do {
            input = JOptionPane.showInputDialog(mensaje);
            if (input == null || input.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Error: El campo no puede estar vacío. Intente otra vez.");
            }
        } while (input == null || input.trim().isEmpty());
        return input.trim();
    }

    private int pedirNumero(String mensaje, int min, int max) {
        int num = -1;
        String input;

        while (num < min || num > max) {
            input = JOptionPane.showInputDialog(mensaje + " (" + min + "-" + max + "):");
            if (input == null) {
                return -1;
            }

            try {
                num = Integer.parseInt(input);
                if (num < min || num > max) {
                    JOptionPane.showMessageDialog(null, "El valor debe estar entre " + min + " y " + max);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido");
            }
        }
        return num;
    }

    public void ejecutar() {
        JOptionPane.showMessageDialog(null, "Bienvenido a F1 Manager!");

        boolean continuar = true;
        while (continuar) {
            String menu = "=== F1 Manager ===\n" + "1. Registrar equipo\n" + "2. Registrar corredor\n"
                    + "3. Asignar corredor principal\n" + "4. Ver equipos y corredores\n" + "5. Simular carrera\n"
                    + "6. Salir\n" + "Seleccione una opción:";

            String opcion = JOptionPane.showInputDialog(menu);

            if (opcion == null) {
                break;
            }

            switch (opcion) {
                case "1" -> registrarEquipo();
                case "2" -> registrarCorredor();
                case "3" -> asignarCorredorPrincipal();
                case "4" -> mostrarDatos();
                case "5" -> simularCarrera();
                case "6" -> continuar = false;
                default -> JOptionPane.showMessageDialog(null, "Opción no válida. Intente nuevamente.");
            }
        }
        JOptionPane.showMessageDialog(null, "¡Gracias por usar F1 Manager!");
    }

    private void registrarEquipo() {
        if (equipos.size() >= 10) {
            JOptionPane.showMessageDialog(null, "Error: Ya se han registrado 10 equipos (límite máximo).");
            return;
        }

        String nombre = pedirTexto("Ingrese el nombre del equipo:");
        int performance = pedirNumero("Ingrese el nivel de performance del carro", 0, 10);
        if (performance == -1) {
            return;
        }

        String presupuestoStr = JOptionPane.showInputDialog("Ingrese el presupuesto del equipo:");
        if (presupuestoStr == null) {
            return;
        }

        double presupuesto;
        try {
            presupuesto = Double.parseDouble(presupuestoStr);
            if (presupuesto <= 0) {
                JOptionPane.showMessageDialog(null, "Error: El presupuesto debe ser un valor positivo");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Ingrese un presupuesto válido");
            return;
        }

        Equipo equipo = new Equipo(nombre, performance, presupuesto);
        equipos.add(equipo);

        GestorReportes.generarReporteEquipos(equipos);

        JOptionPane.showMessageDialog(null,
                "Equipo registrado exitosamente!\n" + "ID: " + equipo.getId() + "\n" + "Nombre: " + equipo.getNombre()
                        + "\n" + "Performance: " + equipo.getPerformance() + "\n" + "Presupuesto: $"
                        + String.format("%.0f", equipo.getPresupuesto()));
    }

    private void registrarCorredor() {
        if (equipos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Debe registrar al menos un equipo antes de agregar corredores");
            return;
        }

        String[] opciones = new String[equipos.size()];
        for (int i = 0; i < equipos.size(); i++) {
            opciones[i] = equipos.get(i).toString();
        }

        String equipoElegido = (String) JOptionPane.showInputDialog(null,
                "Seleccione el equipo:", "Registro de Corredor",
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        if (equipoElegido == null) {
            return;
        }

        Equipo equipo = null;
        for (Equipo e : equipos) {
            if (e.toString().equals(equipoElegido)) {
                equipo = e;
                break;
            }
        }

        if (equipo.getCorredores().size() >= 2) {
            JOptionPane.showMessageDialog(null, "Error: Este equipo ya tiene 2 corredores (límite máximo)");
            return;
        }

        String nombre = pedirTexto("Ingrese el nombre del corredor:");

        int numero = -1;
        boolean numeroValido = false;
        while (!numeroValido) {
            String numStr = JOptionPane.showInputDialog("Ingrese el número del corredor:");
            if (numStr == null) {
                return;
            }

            try {
                numero = Integer.parseInt(numStr);
                if (numero <= 0) {
                    JOptionPane.showMessageDialog(null, "Error: El número debe ser positivo");
                } else if (numerosUsados.contains(numero)) {
                    JOptionPane.showMessageDialog(null, "Error: Este número ya está en uso. Elija otro número.");
                } else {
                    numeroValido = true;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido");
            }
        }

        int habilidad = pedirNumero("Ingrese el nivel de habilidad", 0, 10);
        if (habilidad == -1) {
            return;
        }

        int experiencia = pedirNumero("Ingrese el nivel de experiencia", 0, 10);
        if (experiencia == -1) {
            return;
        }

        Corredor corredor = new Corredor(nombre, numero, habilidad, experiencia);
        equipo.agregarCorredor(corredor);
        numerosUsados.add(numero);

        GestorReportes.generarReporteCorredores(equipos);

        JOptionPane.showMessageDialog(null,
                "¡Corredor registrado exitosamente!\n" + "ID: " + corredor.getId() + "\n" + "Nombre: "
                        + corredor.getNombre() + "\n" + "Número: " + corredor.getNumero() + "\n" + "Equipo: "
                        + equipo.getNombre());
    }

    private void asignarCorredorPrincipal() {
        if (equipos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: No hay equipos registrados");
            return;
        }

        String[] opciones = new String[equipos.size()];
        for (int i = 0; i < equipos.size(); i++) {
            opciones[i] = equipos.get(i).toString();
        }

        String equipoElegido = (String) JOptionPane.showInputDialog(null,
                "Seleccione el equipo:", "Asignar Corredor Principal",
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        if (equipoElegido == null) {
            return;
        }

        Equipo equipo = null;
        for (Equipo e : equipos) {
            if (e.toString().equals(equipoElegido)) {
                equipo = e;
                break;
            }
        }

        if (equipo.getCorredores().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Error: Este equipo no tiene corredores ");
            return;
        }
        String[] corredorOpciones = new String[equipo.getCorredores().size()];
        for (int i = 0; i < equipo.getCorredores().size(); i++) {
            corredorOpciones[i] = equipo.getCorredores().get(i).toString();
        }

        String corredorElegido = (String) JOptionPane.showInputDialog(null,
                "Seleccione el corredor principal:", "Corredor Principal",
                JOptionPane.QUESTION_MESSAGE, null, corredorOpciones, corredorOpciones[0]);

        if (corredorElegido == null) {
            return;
        }

        String nombreCorredor = corredorElegido.split(" \\(#")[0];
        if (equipo.asignarCorredorPrincipal(nombreCorredor)) {
            JOptionPane.showMessageDialog(null, "¡Corredor principal asignado!\n" + nombreCorredor
                    + " es ahora el corredor principal de " + equipo.getNombre());
        } else {
            JOptionPane.showMessageDialog(null, "Error: No se pudo asignar el corredor principal");
        }
    }

    private void mostrarDatos() {
        if (equipos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay equipos registrados");
            return;
        }

        StringBuilder info = new StringBuilder("=== EQUIPOS Y CORREDORES REGISTRADOS ===\n\n");

        for (Equipo equipo : equipos) {
            info.append("EQUIPO: ").append(equipo.getNombre()).append(" (").append(equipo.getId()).append(")\n");
            info.append("Performance: ").append(equipo.getPerformance()).append("\n");
            info.append("Presupuesto: $").append(String.format("%.0f", equipo.getPresupuesto())).append("\n");

            if (equipo.getCorredorPrincipal() != null) {
                info.append("Corredor Principal: ").append(equipo.getCorredorPrincipal().getNombre()).append("\n");
            } else {
                info.append("Corredor Principal: No asignado\n");
            }

            info.append("Corredores registrados:\n");
            if (equipo.getCorredores().isEmpty()) {
                info.append("  - Ninguno\n");
            } else {
                for (Corredor c : equipo.getCorredores()) {
                    info.append("  - ").append(c.getNombre()).append(" (#").append(c.getNumero())
                            .append(") - Hab: ").append(c.getHabilidad()).append(", Exp: ").append(c.getExperiencia())
                            .append("\n");
                }
            }
            info.append("\n");
        }

        JOptionPane.showMessageDialog(null, info.toString());
    }

    private void simularCarrera() {
        if (equipos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe registrar al menos un equipo para simular una carrera.");
            return;
        }
        int equiposConPrincipal = 0;
        for (Equipo e : equipos) {
            if (e.getCorredorPrincipal() != null) {
                equiposConPrincipal++;
            }
        }
        if (equiposConPrincipal < 2) {
            JOptionPane.showMessageDialog(null,
                    "Debe haber al menos dos equipos con corredor principal para simular una carrera.");
            return;
        }
        String nombreCarrera = pedirTexto("Ingrese el nombre de la carrera:");
        int vueltas = pedirNumero("Ingrese el número de vueltas", 1, 100);
        if (vueltas == -1) {
            return;
        }
        Carrera carrera = new Carrera(nombreCarrera, vueltas);
        carrera.simular(equipos);

        GestorReportes.generarReporteCarrera(carrera);

        JOptionPane.showMessageDialog(null, carrera.generarPodio());
    }

    public static void main(String[] args) {
        new F1ManagerApplication().ejecutar();
    }
}
