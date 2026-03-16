package edificiointeligente;

public class Sensor {

    private int humedad;
    private boolean error;

    public Sensor() {
        error = false;
    }

    public void registrarHumedad(int valor) {

        if (valor >= 0 && valor <= 100) {

            humedad = valor;
            error = false;

        } else {

            error = true;
            System.out.println("Error: valor de humedad fuera de rango");
        }
    }

    public boolean isError() {
        return error;
    }

    public int getHumedad() {
        return humedad;
    }
}

