public class CuentaAhorro extends CuentaBancaria {

    // Atributo
    private String fechaApertura;

    // Constructor
    public CuentaAhorro(String numeroCuenta, String titular, double saldoInicial, String fechaApertura) {

        super(numeroCuenta, titular, saldoInicial, 2.5);

        if (saldoInicial >= 10000) {
            this.fechaApertura = fechaApertura;
        } else {
            System.out.println("Error: El saldo mínimo para abrir una cuenta de ahorro es $10000.");
        }

    }

    // Metodos
    @Override
    public void retirar(double monto) {

        if (monto <= getSaldo()) {

            setSaldo(getSaldo() - monto);

            System.out.println("Retiro realizado correctamente.");
            System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));

        } else {

            System.out.println("Error: Saldo insuficiente.");

        }

    }

    @Override
    public void mostrarInfo() {

        super.mostrarInfo();

        System.out.println("Fecha de apertura: " + fechaApertura);
    }

}