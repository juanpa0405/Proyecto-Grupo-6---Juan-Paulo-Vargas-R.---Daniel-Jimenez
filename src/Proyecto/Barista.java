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
public class Barista {

    private final String[] Menu_bebidas = {
        "Café normal", "Capuchino", "Capuchino con vainilla",
        "Chocolate", "Moka", "Te chai", "Café frio"
    };

    private Pedido[] pedidos;
    private int contadorPedidos;
    private Empleado[] empleados;

    public Barista(Empleado[] empleados) {
        this.pedidos = new Pedido[100];
        this.contadorPedidos = 0;
        this.empleados = empleados;
    }

    private String buscarNombreEmpleado(String idEmpleado) {
        if (empleados == null) {
            return "ID Desconocido";
        }

        for (int i = 0; i < empleados.length; i++) {
            if (empleados[i] != null
                    && empleados[i].id.equalsIgnoreCase(idEmpleado.trim())) {
                return empleados[i].nombre;
            }
        }
        return "ID Desconocido";
    }

    private int buscarPedidoPorId(String idEmpleado) {
        for (int i = 0; i < contadorPedidos; i++) {
            if (pedidos[i] != null
                    && pedidos[i].getIdEmpleado().equalsIgnoreCase(idEmpleado)) {
                return i;
            }
        }
        return -1;
    }

    public void realizarReserva(String idEmpleado, String nombreBebida, String horaEntrega) {
        idEmpleado = idEmpleado.trim().toUpperCase();

        if (buscarPedidoPorId(idEmpleado) != -1) {
            JOptionPane.showMessageDialog(null,
                    "Ya tienes una reserva asignada.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (contadorPedidos < pedidos.length) {

            pedidos[contadorPedidos] = new Pedido(idEmpleado,
                    nombreBebida.trim(),
                    horaEntrega.trim());

            contadorPedidos++;

            String nombre = buscarNombreEmpleado(idEmpleado);

            JOptionPane.showMessageDialog(null,
                    "Pedido de " + nombre + " asignado.",
                    "Reserva Exitosa",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null,
                    "No hay espacio para más pedidos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void modificarReserva() {
        String idEmpleado = JOptionPane.showInputDialog(null,
                "Ingrese ID de Empleado para modificar:");

        if (idEmpleado == null) {
            return;
        }

        idEmpleado = idEmpleado.trim().toUpperCase();

        int indice = buscarPedidoPorId(idEmpleado);

        if (indice == -1) {
            JOptionPane.showMessageDialog(null,
                    "No se encontró una reserva para ese ID.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        Pedido p = pedidos[indice];

        String mensajeActual = "Reserva actual: "
                + p.getNombreBebida()
                + " a las "
                + p.getHoraEntrega()
                + "\nIngrese la NUEVA Bebida:";

        String nuevaBebida = JOptionPane.showInputDialog(null,
                mensajeActual,
                "Modificar Pedido",
                JOptionPane.QUESTION_MESSAGE);

        if (nuevaBebida == null) {
            return;
        }

        String nuevaHora = JOptionPane.showInputDialog(null,
                "Ingrese la NUEVA Hora de Entrega:");

        if (nuevaHora == null) {
            return;
        }

        p.setNombreBebida(nuevaBebida.trim());
        p.setHoraEntrega(nuevaHora.trim());

        String nombre = buscarNombreEmpleado(idEmpleado);

        JOptionPane.showMessageDialog(null,
                "Reserva de " + nombre + " modificada con éxito.",
                "Modificación Exitosa",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void listarPedidos() {
        if (contadorPedidos == 0) {
            JOptionPane.showMessageDialog(null,
                    "No hay pedidos de Barista registrados hoy.",
                    "Pedidos",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String resultado = "Lista de Pedidos:\n\n";

        for (int i = 0; i < contadorPedidos; i++) {
            Pedido p = pedidos[i];

            String nombre = buscarNombreEmpleado(p.getIdEmpleado());

            resultado += "ID: " + p.getIdEmpleado()
                    + " | Empleado: " + nombre
                    + " | Bebida: " + p.getNombreBebida()
                    + " | Entrega: " + p.getHoraEntrega()
                    + "\n";
        }

        JOptionPane.showMessageDialog(null,
                resultado,
                "Visualización de Pedidos",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
