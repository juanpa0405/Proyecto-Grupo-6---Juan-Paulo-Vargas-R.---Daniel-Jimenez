
package Proyecto;

import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author juamp
 */

public class EntrenadorGym {

    // Días y horas disponibles
    private String[] dias = {"Lunes", "Martes", "Miércoles"};
    private String[] horas = {"2 PM", "3 PM", "4 PM", "5 PM", "6 PM", "7 PM"};

    // Matriz de reservas: [día][hora] guarda SOLO el ID del empleado
    private String[][] reservas;

    public EntrenadorGym() {
        reservas = new String[dias.length][horas.length];

        // Si quieres precargar alguna cita de ejemplo, lo haces aquí:
        // reservas[0][2] = "E01"; // Lunes 4 PM → reservado por E01
    }

    // ----- Getters básicos para usar en los menús -----

    public String[] getDias() {
        return dias;
    }

    public String[] getHoras() {
        return horas;
    }

    // ----- Mostrar todas las reservas en formato tabla -----

    public void mostrarReservas() {
        String texto = "CITAS DEL GIMNASIO\n\n";

        for (int i = 0; i < dias.length; i++) {
            texto += "--- " + dias[i] + " ---\n";

            for (int j = 0; j < horas.length; j++) {
                texto += horas[j] + ": ";
                if (reservas[i][j] == null) {
                    texto += "Disponible\n";
                } else {
                    texto += "Reservado por ID: " + reservas[i][j] + "\n";
                }
            }
            texto += "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

    // ----- Reservar cita para el empleado actual -----

    public void reservarCita(String dia, String hora, Empleado empleado) {

        int diaIndex = buscarIndice(dias, dia);
        int horaIndex = buscarIndice(horas, hora);

        if (diaIndex == -1 || horaIndex == -1) {
            JOptionPane.showMessageDialog(null, "Día u hora no válidos.");
            return;
        }

        if (reservas[diaIndex][horaIndex] != null) {
            JOptionPane.showMessageDialog(null,
                    "Esa cita ya está reservada por el ID: " + reservas[diaIndex][horaIndex]);
            return;
        }

        reservas[diaIndex][horaIndex] = empleado.id;  // guardamos el ID

        JOptionPane.showMessageDialog(null,
                "Cita reservada con éxito.\n"
                + "Día: " + dia + "\n"
                + "Hora: " + hora + "\n"
                + "Empleado: " + empleado.nombre + " (ID " + empleado.id + ")");
    }

    // ----- Liberar cita -----

    public void liberarCita(String dia, String hora) {

        int diaIndex = buscarIndice(dias, dia);
        int horaIndex = buscarIndice(horas, hora);

        if (diaIndex == -1 || horaIndex == -1) {
            JOptionPane.showMessageDialog(null, "Día u hora no válidos.");
            return;
        }

        if (reservas[diaIndex][horaIndex] == null) {
            JOptionPane.showMessageDialog(null,
                    "La cita del " + dia + " a las " + hora + " ya estaba libre.");
            return;
        }

        String idAnterior = reservas[diaIndex][horaIndex];

        reservas[diaIndex][horaIndex] = null;  // liberamos

        JOptionPane.showMessageDialog(null,
                "Cita liberada con éxito.\n"
                + "Día: " + dia + "\n"
                + "Hora: " + hora + "\n"
                + "Antes estaba reservada por ID: " + idAnterior);
    }

    //Apoyo
    private int buscarIndice(String[] arreglo, String valor) {
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i].equals(valor)) {
                return i;
            }
        }
        return -1;
    }
}
