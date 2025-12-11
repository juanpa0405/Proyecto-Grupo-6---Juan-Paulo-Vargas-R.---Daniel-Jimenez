/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author juamp
 */
public class Cine {

    private int filas;
    private int columnas;
    private char[][] estados;        // 'L' = libre, 'O' = ocupado
    private String[][] idEmpleado;
    private String[][] nombreEmpleado;
    private String horario;
    private String pelicula;
    private int salaActual;  
    
    
    public Cine() {
        
        salaActual = 1; 
        configurarSala(); // define filas/columnas y crea las matrices
        
        pelicula = "Pelicula inicial";
        horario = "3:00 pm";

        estados = new char[filas][columnas];
        idEmpleado = new String[filas][columnas];
        nombreEmpleado = new String[filas][columnas];

        // Todos los asientos empiezan libres
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                estados[i][j] = 'L';
                idEmpleado[i][j] = null;
                nombreEmpleado[i][j] = null;
            }
        }
    }
    
    private void configurarSala() {
        if (salaActual == 1) {
            // Sala 1: 5 x 5 = 25 asientos
            filas = 5;
            columnas = 5;
        } else {
            // Sala 2: 5 x 6 = 30 asientos
            filas = 5;
            columnas = 6;
        }

        estados = new char[filas][columnas];
        idEmpleado = new String[filas][columnas];
        nombreEmpleado = new String[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                estados[i][j] = 'L';
                idEmpleado[i][j] = null;
                nombreEmpleado[i][j] = null;
            }
        }
    }
    
    public void cambiarSala() {
        if (salaActual == 1) {
            salaActual = 2;
        } else {
            salaActual = 1;
        }
        configurarSala(); // reinicia asientos con el nuevo tamaño
    }
    
    public int getSalaActual() {
        return salaActual;
    }
    
    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String nueva) {
        if (nueva != null && !nueva.equals("")) {
            pelicula = nueva;
        }
    }
    public String getHorario() {
        return horario;
    }

    public void setHorario(String nuevoHorario) {
        if (nuevoHorario != null && !nuevoHorario.equals("")) {
            horario = nuevoHorario;
        }
    }

    public char getEstado(int fila, int col) {
        return estados[fila][col];
    }

    public String getNombreEmpleado(int fila, int col) {
        return nombreEmpleado[fila][col];
    }

    public String getIdEmpleado(int fila, int col) {
        return idEmpleado[fila][col];
    }

    // Asignar asiento a un empleado
    public boolean asignarAsiento(int fila, int col, String id, String nombre) {
        if (fila < 0 || fila >= filas) {
            return false;
        }
        if (col < 0 || col >= columnas) {
            return false;
        }

        if (estados[fila][col] == 'O') {
            return false; // ya ocupado
        }

        estados[fila][col] = 'O';
        idEmpleado[fila][col] = id;
        nombreEmpleado[fila][col] = nombre;
        return true;
    }

    // Liberar asiento
    public boolean liberarAsiento(int fila, int col) {
        if (fila < 0 || fila >= filas) {
            return false;
        }
        if (col < 0 || col >= columnas) {
            return false;
        }

        if (estados[fila][col] == 'L') {
            return false; // ya estaba libre
        }

        estados[fila][col] = 'L';
        idEmpleado[fila][col] = null;
        nombreEmpleado[fila][col] = null;
        return true;
    }

    // info de la sala
    public String generarResumenSala() {
        int ocupados = 0;
        int libres = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (estados[i][j] == 'O') {
                    ocupados++;
                } else {
                    libres++;
                }
            }
        }
        
        int total = filas * columnas;

        String res = "";
        res += "Sala actual: " + salaActual + "\n";
        res = "Película: " + pelicula + "\n";
        res += "Horario: " + horario + "\n";
        res += "Filas: " + filas + "  Columnas: " + columnas + "\n";
        res += "Total asientos: " + (filas * columnas) + "\n";
        res += "Ocupados: " + ocupados + "\n";
        res += "Libres: " + libres + "\n";

        return res;
    }
}
