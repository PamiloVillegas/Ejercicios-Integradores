package gestionproyecto;

public class Entrenamiento {

    private int duracionMinutos;
    private Reloj inicio;
    private Reloj fin;

    public Entrenamiento(Reloj inicio, Reloj fin) {

        if (fin.enMinutos() <= inicio.enMinutos()) {
            throw new IllegalArgumentException("La hora de fin debe ser posterior a la de inicio");
        }

        this.inicio = inicio;
        this.fin = fin;

        duracionMinutos = fin.enMinutos() - inicio.enMinutos();
    }

    public Entrenamiento(int minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException("Duración inválida");
        }

        duracionMinutos = minutos;
    }

    public Entrenamiento(int horas, int minutos) {

        if (horas < 0 || minutos < 0) {
            throw new IllegalArgumentException("Duración inválida");
        }

        duracionMinutos = (horas * 60) + minutos;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }
}

