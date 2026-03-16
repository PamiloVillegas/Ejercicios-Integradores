package gestionproyecto;

public class MainProyecto {

    public static void main(String[] args) {

        Tarea tarea = new Tarea("Proyecto de atletismo");

        Reloj inicio = new Reloj(10, 0);
        Reloj fin = new Reloj(11, 30);

        Entrenamiento s1 = new Entrenamiento(inicio, fin);
        Entrenamiento s2 = new Entrenamiento(10);
        Entrenamiento s3 = new Entrenamiento(1, 5);

        tarea.registrarSesion(s1);
        tarea.registrarSesion(s2);
        tarea.registrarSesion(s3);

        tarea.finalizarTarea();
    }
}

