package edificiointeligente;

public class Ascensor {

    private int pisoActual;
    private int pisoMinimo;
    private int pisoMaximo;

    public Ascensor(int pisoMinimo, int pisoMaximo) {

        this.pisoMinimo = pisoMinimo;
        this.pisoMaximo = pisoMaximo;
        this.pisoActual = pisoMinimo;
    }

    public void irAPiso(int piso) {

        if (piso >= pisoMinimo && piso <= pisoMaximo) {

            pisoActual = piso;
            System.out.println("Ascensor moviéndose al piso " + pisoActual);

        } else {

            System.out.println("Piso fuera de rango");
        }
    }

    public int getPisoActual() {
        return pisoActual;
    }
}

