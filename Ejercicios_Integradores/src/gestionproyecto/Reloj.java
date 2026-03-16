package gestionproyecto;

public class Reloj {

    private int hora;
    private int minuto;

    public Reloj(int hora, int minuto) {

        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59) {
            throw new IllegalArgumentException("Hora inválida");
        }

        this.hora = hora;
        this.minuto = minuto;
    }

    public int enMinutos() {
        return hora * 60 + minuto;
    }

    public String mostrarHora() {
        return hora + ":" + minuto;
    }
}

