package edificiointeligente;

public class Termostato {

    private int temperatura;
    private final int MIN = 15;
    private final int MAX = 30;

    public Termostato(int temperaturaInicial) {

        if (temperaturaInicial >= MIN && temperaturaInicial <= MAX) {
            temperatura = temperaturaInicial;
        } else {
            temperatura = 22; // valor seguro
        }
    }

    public void setTemperatura(int nuevaTemperatura) {

        if (nuevaTemperatura >= MIN && nuevaTemperatura <= MAX) {

            temperatura = nuevaTemperatura;
            System.out.println("Temperatura ajustada a " + temperatura);

        } else {

            System.out.println("Temperatura fuera de rango");
        }
    }

    public int getTemperatura() {
        return temperatura;
    }
}

