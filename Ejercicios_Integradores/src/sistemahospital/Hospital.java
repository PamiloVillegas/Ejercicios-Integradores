package sistemahospital;

import java.util.ArrayList;

public class Hospital {

    private String nombre;
    private ArrayList<Departamento> departamentos;
    private ArrayList<Medico> medicos;
    private ArrayList<Paciente> pacientes;

    public Hospital(String nombre) {

        this.nombre = nombre;

        departamentos = new ArrayList<>();
        medicos = new ArrayList<>();
        pacientes = new ArrayList<>();
    }

    public void agregarDepartamento(Departamento d) {
        departamentos.add(d);
    }

    public void agregarMedico(Medico m) {
        medicos.add(m);
    }

    public void agregarPaciente(Paciente p) {
        pacientes.add(p);
    }
}

