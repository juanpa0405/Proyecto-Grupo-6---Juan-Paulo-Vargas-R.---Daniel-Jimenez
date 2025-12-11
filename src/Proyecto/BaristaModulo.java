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

public class BaristaModulo {

    public static void ejecutarModulo(Barista barista, Empleado empleadoActual) {

        int opcion = -1;

        while (opcion != 0) {

            String menu = "Módulo Barista\n\n"
                    + "Empleado actual: " + empleadoActual.id + " - " + empleadoActual.nombre + "\n\n"
                    + "1. Listar pedidos\n"
                    + "2. Realizar pedido (reserva)\n"
                    + "3. Modificar pedido existente\n"
                    + "0. Volver";

            String input = JOptionPane.showInputDialog(null,
                    menu,
                    "Gestión del Barista",
                    JOptionPane.PLAIN_MESSAGE);

            if (input == null || input.trim().equals("0")) {
                opcion = 0;
                continue;
            }

            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "Ingrese una opción numérica válida.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                continue;
            }

            switch (opcion) {
                case 1:
                    barista.listarPedidos();
                    break;
                case 2:
                    ejecutarReservaBarista(barista, empleadoActual);
                    break;
                case 3:
                    barista.modificarReserva();
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Opción no reconocida.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void ejecutarReservaBarista(Barista barista, Empleado empleadoActual) {


        String bebida = JOptionPane.showInputDialog(null,
                "Ingrese Bebida (Ej: Café normal, Moka):",
                "Pedido",
                JOptionPane.QUESTION_MESSAGE);

        if (bebida == null) {
            return;
        }

        String hora = JOptionPane.showInputDialog(null,
                "Ingrese Hora de Entrega (Ej: 10 AM):",
                "Pedido",
                JOptionPane.QUESTION_MESSAGE);

        if (hora == null) {
            return;
        }

        barista.realizarReserva(empleadoActual.id, bebida, hora);
    }
}

