package edificiointeligente;

public class ControladorEdificio {

    private Ascensor ascensor;
    private Termostato termostato;
    private Sensor sensor;

    public ControladorEdificio(Ascensor ascensor, Termostato termostato, Sensor sensor) {

        this.ascensor = ascensor;
        this.termostato = termostato;
        this.sensor = sensor;
    }

    // Recibir lectura del sensor
    public void actualizarSensor(int humedad) {

        sensor.registrarHumedad(humedad);

        if (sensor.isError()) {

            System.out.println("Sensor en error. Activando temperatura segura.");

            termostato.setTemperatura(22); // valor seguro
        }
    }

    // Cambiar temperatura manualmente
    public void cambiarTemperatura(int temperatura) {

        if (sensor.isError()) {

            System.out.println("No se puede cambiar la temperatura mientras el sensor esté en error.");

        } else {

            termostato.setTemperatura(temperatura);
        }
    }

    // Solicitar ascensor
    public void solicitarAscensor(int piso) {

        ascensor.irAPiso(piso);
    }
}

