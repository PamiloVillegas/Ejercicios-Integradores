package edificiointeligente;

public class MainEdificio {

    public static void main(String[] args) {

        Ascensor ascensor = new Ascensor(0, 10);
        Termostato termostato = new Termostato(22);
        Sensor sensor = new Sensor();

        ControladorEdificio controlador =
                new ControladorEdificio(ascensor, termostato, sensor);


        controlador.actualizarSensor(45);

        controlador.cambiarTemperatura(25);

        controlador.solicitarAscensor(5);

        controlador.actualizarSensor(150);

        controlador.cambiarTemperatura(28);

        controlador.solicitarAscensor(12);
    }
}

