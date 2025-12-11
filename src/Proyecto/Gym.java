/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

import javax.swing.JOptionPane;

/**
 *
 * @author juamp
 */

 public class Gym {

    // Módulo estático para usar desde el JFrame
    public static void ejecutarModulo(EntrenadorGym gym, Empleado empleadoActual) {

        int opcion = -1;

        while (opcion != 0) {

            String menu = "Gestión del Gimnasio\n\n"
                    + "Empleado actual: " + empleadoActual.id + " - " + empleadoActual.nombre + "\n\n"
                    + "1. Ver horarios y reservas\n"
                    + "2. Reservar cita\n"
                    + "3. Liberar cita\n"
                    + "0. Volver";

            String input = JOptionPane.showInputDialog(null, menu, "Menú Gym", JOptionPane.QUESTION_MESSAGE);

            if (input == null) { // Cancelar
                opcion = 0;
                continue;
            }

            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una opción numérica válida.");
                continue;
            }

            switch (opcion) {
                case 1:
                    gym.mostrarReservas();
                    break;
                case 2:
                    ejecutarReserva(gym, empleadoActual);
                    break;
                case 3:
                    ejecutarLiberacion(gym);
                    break;
                case 0:
                    // salir del módulo
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no reconocida.");
            }
        }
    }

    private static void ejecutarReserva(EntrenadorGym gym, Empleado empleadoActual) {

        String[] dias = gym.getDias();
        String[] horas = gym.getHoras();

        String dia = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el día:",
                "Reservar cita",
                JOptionPane.QUESTION_MESSAGE,
                null,
                dias,
                dias[0]
        );

        if (dia == null) {
            return;
        }

        String hora = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione la hora:",
                "Reservar cita",
                JOptionPane.QUESTION_MESSAGE,
                null,
                horas,
                horas[0]
        );

        if (hora == null) {
            return;
        }

        // No pedimos ID, usamos el empleadoActual
        gym.reservarCita(dia, hora, empleadoActual);
    }

    private static void ejecutarLiberacion(EntrenadorGym gym) {

        String[] dias = gym.getDias();
        String[] horas = gym.getHoras();

        String dia = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el día:",
                "Liberar cita",
                JOptionPane.QUESTION_MESSAGE,
                null,
                dias,
                dias[0]
        );

        if (dia == null) {
            return;
        }

        String hora = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione la hora:",
                "Liberar cita",
                JOptionPane.QUESTION_MESSAGE,
                null,
                horas,
                horas[0]
        );

        if (hora == null) {
            return;
        }

        gym.liberarCita(dia, hora);
    }
}

