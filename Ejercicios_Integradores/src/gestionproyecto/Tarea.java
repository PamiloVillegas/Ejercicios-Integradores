package gestionproyecto;

import java.util.ArrayList;

public class Tarea {

    private String nombre;
    private boolean finalizada;
    private ArrayList<Entrenamiento> sesiones;

    public Tarea(String nombre) {

        this.nombre = nombre;
        sesiones = new ArrayList<>();
        finalizada = false;
    }

    public void registrarSesion(Entrenamiento e) {
        sesiones.add(e);
        System.out.println("Sesión registrada: " + e.getDuracionMinutos() + " minutos");
    }

    public int calcularTotalMinutos() {

        int total = 0;

        for (Entrenamiento e : sesiones) {
            total += e.getDuracionMinutos();
        }

        return total;
    }

    public void finalizarTarea() {

        int total = calcularTotalMinutos();

        if (total >= 180) {
            finalizada = true;
            System.out.println("Tarea finalizada. Tiempo total: " + total + " minutos");

        } else {
            System.out.println("No se puede finalizar. Solo hay " + total + " minutos registrados");
        }
    }
}

