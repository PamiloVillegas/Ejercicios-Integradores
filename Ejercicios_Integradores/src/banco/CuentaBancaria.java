package banco;

public class CuentaBancaria {

    private double saldo;

    public CuentaBancaria(double saldoInicial) {

        if (saldoInicial >= 0) {
            saldo = saldoInicial;
        } else {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo");
        }
    }

    public boolean retirar(double monto) {

        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            return true;
        }

        return false;
    }

    public double getSaldo() {
        return saldo;
    }
}

