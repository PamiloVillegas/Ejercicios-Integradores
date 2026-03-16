package sistemaviajes;

public class MainViaje {

    public static void main(String[] args) {

        Vuelo vuelo = new Vuelo(2);

        Usuario u1 = new Usuario("Laura");
        Usuario u2 = new Usuario("Carlos");
        Usuario u3 = new Usuario("Ana");

        SolicitudBeca becaAprobada = new SolicitudBeca(true);
        SolicitudBeca becaNormal = new SolicitudBeca(false);

        vuelo.reservar(u1, becaNormal);
        vuelo.reservar(u2, becaNormal);
        vuelo.reservar(u3, becaAprobada);

        vuelo.mostrarEstado();
    }
}

