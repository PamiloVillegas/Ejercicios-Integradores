package sistemaviajes;

import java.util.ArrayList;

public class Vuelo {

    private int capacidad;
    private ArrayList<Usuario> pasajeros;
    private ArrayList<Usuario> listaEspera;

    public Vuelo(int capacidad) {

        this.capacidad = capacidad;
        pasajeros = new ArrayList<>();
        listaEspera = new ArrayList<>();
    }

    public void reservar(Usuario usuario, SolicitudBeca beca) {

        if (pasajeros.size() < capacidad) {

            pasajeros.add(usuario);

            System.out.println("Reserva confirmada para " + usuario.getNombre());

        } else {

            if (listaEspera.contains(usuario)) {

                System.out.println("El usuario ya está en lista de espera");
                return;
            }

            if (beca.isAprobada()) {

                listaEspera.add(0, usuario);

                System.out.println(usuario.getNombre() + " agregado al inicio de la lista de espera (prioridad por beca)");

            } else {

                listaEspera.add(usuario);

                System.out.println(usuario.getNombre() + " agregado a lista de espera");
            }
        }
    }

    public void mostrarEstado() {

        System.out.println("\nPasajeros confirmados:");

        for (Usuario u : pasajeros) {
            System.out.println(u.getNombre());
        }

        System.out.println("\nLista de espera:");

        for (Usuario u : listaEspera) {
            System.out.println(u.getNombre());
        }
    }
}

