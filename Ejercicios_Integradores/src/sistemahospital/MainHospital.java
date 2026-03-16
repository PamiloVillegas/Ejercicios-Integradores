package sistemahospital;

public class MainHospital {

    public static void main(String[] args) {

        Hospital hospital = new Hospital("Hospital Central");

        Departamento cardiologia = new Departamento("Cardiología");

        Medico medico1 = new Medico("Dr. Pérez", "Cardiólogo");

        Paciente paciente1 = new Paciente("Laura");

        Cita cita1 = new Cita(paciente1, medico1, "20/05/2026");

        cardiologia.agregarCita(cita1);

        hospital.agregarDepartamento(cardiologia);
        hospital.agregarMedico(medico1);
        hospital.agregarPaciente(paciente1);

        cardiologia.mostrarCitas();
    }
}

