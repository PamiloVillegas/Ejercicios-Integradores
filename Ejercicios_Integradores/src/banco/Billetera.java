package banco;

import java.util.ArrayList;

public class Billetera {

    private double saldo;
    private ArrayList<String> historial;

    public Billetera() {
        saldo = 0;
        historial = new ArrayList<>();
    }
    //Recarga Billetera desde la Cuenta
    public void recargar(CuentaBancaria cuenta, double monto) {

        if (monto <= 0) {

            historial.add("RECARGA - " + monto + " - FALLÓ (monto inválido)");
            System.out.println("Monto inválido");
            return;
        }

        boolean retiroExitoso = cuenta.retirar(monto);

        if (retiroExitoso) {

            saldo += monto;
            historial.add("RECARGA - " + monto + " - EXITOSA");

            System.out.println("Recarga realizada");

        } else {

            historial.add("RECARGA - " + monto + " - FALLÓ (saldo insuficiente)");
            System.out.println("No hay saldo suficiente en la cuenta");
        }
    }

    // Pago desde billetera
    public void pagar(double monto) {

        if (monto > 0 && monto <= saldo) {

            saldo -= monto;

            historial.add("PAGO - " + monto + " - EXITOSO");

            System.out.println("Pago realizado");

        } else {

            historial.add("PAGO - " + monto + " - FALLÓ (saldo insuficiente)");

            System.out.println("No hay saldo suficiente en la billetera");
        }
    }

    public void mostrarHistorial() {

        System.out.println("\nHistorial de operaciones:");

        for (String operacion : historial) {
            System.out.println(operacion);
        }
    }

    public double getSaldo() {
        return saldo;
    }
}

