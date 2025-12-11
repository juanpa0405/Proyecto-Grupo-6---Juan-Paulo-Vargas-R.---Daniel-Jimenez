/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Proyecto;

/**
 *
 * @author juamp
 */
public class ClasesGrupales {

    private int cupoMaximo;

    private int reservasBaile7;
    private int reservasBaile8;
    private int reservasYoga7;
    private int reservasYoga8;

    // arreglos para guardar ID y nombre de quien reservó (30 espacios)
    private String[] idBaile7;
    private String[] nombreBaile7;

    private String[] idBaile8;
    private String[] nombreBaile8;

    private String[] idYoga7;
    private String[] nombreYoga7;

    private String[] idYoga8;
    private String[] nombreYoga8;

    public ClasesGrupales() {
        
        cupoMaximo = 30;

        idBaile7 = new String[cupoMaximo];
        nombreBaile7 = new String[cupoMaximo];

        idBaile8 = new String[cupoMaximo];
        nombreBaile8 = new String[cupoMaximo];

        idYoga7 = new String[cupoMaximo];
        nombreYoga7 = new String[cupoMaximo];

        idYoga8 = new String[cupoMaximo];
        nombreYoga8 = new String[cupoMaximo];

        reservasBaile7 = 0;
        reservasBaile8 = 0;
        reservasYoga7 = 0;
        reservasYoga8 = 0;
    }

    // Reserva
    public boolean reservarBaile7(Empleado emp) {
        return reservarEnArreglo(idBaile7, nombreBaile7, emp, "Baile 7 pm");
    }

    public boolean reservarBaile8(Empleado emp) {
        return reservarEnArreglo(idBaile8, nombreBaile8, emp, "Baile 8 pm");
    }

    public boolean reservarYoga7(Empleado emp) {
        return reservarEnArreglo(idYoga7, nombreYoga7, emp, "Yoga 7 pm");
    }

    public boolean reservarYoga8(Empleado emp) {
        return reservarEnArreglo(idYoga8, nombreYoga8, emp, "Yoga 8 pm");
    }

    // método genérico para no repetir tanto código
    private boolean reservarEnArreglo(String[] ids, String[] nombres, Empleado emp, String textoClase) {
        int contador = contarOcupados(ids);

        if (contador >= cupoMaximo) {
            // ya está lleno
            return false;
        }

        // buscar la primera posición libre (null)
        for (int i = 0; i < cupoMaximo; i++) {
            if (ids[i] == null) {
                ids[i] = emp.id;
                nombres[i] = emp.nombre;
                return true;
            }
        }

        // si por alguna razón no encontró espacio
        return false;
    }

    private int contarOcupados(String[] ids) {
        int c = 0;
        for (int i = 0; i < ids.length; i++) {
            if (ids[i] != null) {
                c++;
            }
        }
        return c;
    }

    // Para liberar
    // tipo: "Baile" o "Yoga"
    // horario: "7" o "8"
    // numeroEspacio: 1 a 30
    
    public boolean liberar(String tipo, String horario, int numeroEspacio) {
        int pos = numeroEspacio - 1; // convertir a índice de 0 a 29

        if (pos < 0 || pos >= cupoMaximo) {
            return false;
        }

        if (tipo.equalsIgnoreCase("Baile")) {

            if (horario.equals("7")) {
                return liberarEnArreglo(idBaile7, nombreBaile7, pos);
            } else if (horario.equals("8")) {
                return liberarEnArreglo(idBaile8, nombreBaile8, pos);
            }

        } else if (tipo.equalsIgnoreCase("Yoga")) {

            if (horario.equals("7")) {
                return liberarEnArreglo(idYoga7, nombreYoga7, pos);
            } else if (horario.equals("8")) {
                return liberarEnArreglo(idYoga8, nombreYoga8, pos);
            }
        }

        return false;
    }

    private boolean liberarEnArreglo(String[] ids, String[] nombres, int pos) {
        if (ids[pos] == null) {
            // ya estaba libre
            return false;
        }
        ids[pos] = null;
        nombres[pos] = null;
        return true;
    }

    // Resumen
    public String generarResumen() {
        int b7 = contarOcupados(idBaile7);
        int b8 = contarOcupados(idBaile8);
        int y7 = contarOcupados(idYoga7);
        int y8 = contarOcupados(idYoga8);

        String res = "";
        res += "BAILE 7 pm: " + b7 + " / " + cupoMaximo + "\n";
        res += "BAILE 8 pm: " + b8 + " / " + cupoMaximo + "\n";
        res += "YOGA  7 pm: " + y7 + " / " + cupoMaximo + "\n";
        res += "YOGA  8 pm: " + y8 + " / " + cupoMaximo + "\n";

        return res;
    }
}
