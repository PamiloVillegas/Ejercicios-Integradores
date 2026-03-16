package banco;

public class MainBanco {

    public static void main(String[] args) {

        CuentaBancaria cuenta = new CuentaBancaria(1000);
        Billetera billetera = new Billetera();

        billetera.recargar(cuenta, 400);
        billetera.pagar(50);
        billetera.pagar(300);
        billetera.recargar(cuenta, 400);

        System.out.println("\nSaldo cuenta: " + cuenta.getSaldo());
        System.out.println("Saldo billetera: " + billetera.getSaldo());

        billetera.mostrarHistorial();
    }
}

