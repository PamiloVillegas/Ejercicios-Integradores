package sistemahospital;

import java.util.ArrayList;

public class Departamento {

    private String nombre;
    private ArrayList<Cita> citas;

    public Departamento(String nombre) {
        this.nombre = nombre;
        citas = new ArrayList<>();
    }

    public void agregarCita(Cita cita) {
        citas.add(cita);
    }

    public void mostrarCitas() {

        System.out.println("Departamento: " + nombre);

        for (Cita c : citas) {
            c.mostrarCita();
        }
    }
}

