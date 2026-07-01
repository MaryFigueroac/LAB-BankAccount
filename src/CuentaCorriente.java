public class CuentaCorriente extends CuentaBancaria {

    // Atributos
    private double limiteSobregiro;
    private double porcentajeComisionSobregiro;

    // Constructor
    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial,
                           double limiteSobregiro, double porcentajeComisionSobregiro) {

        super(numeroCuenta, titular, saldoInicial, 0);

        this.limiteSobregiro = limiteSobregiro;
        this.porcentajeComisionSobregiro = porcentajeComisionSobregiro;
    }

    // Constructor
    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial) {

        super(numeroCuenta, titular, saldoInicial, 0);

        limiteSobregiro = 50000;
        porcentajeComisionSobregiro = 5;
    }

    @Override
    public void retirar(double monto) {

        if (monto <= (getSaldo() + limiteSobregiro)) {

            setSaldo(getSaldo() - monto);

            System.out.println("Retiro exitoso.");

            if (getSaldo() < 0) {

                double montoSobregiro = getSaldo() * -1;

                double comision = montoSobregiro * (porcentajeComisionSobregiro / 100);

                setSaldo(getSaldo() - comision);

                System.out.println("Comisión por sobregiro: $" + String.format("%.2f", comision));
            }

            System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));

        } else {

            System.out.println("Error: Supera el límite de sobregiro.");

        }

    }

    @Override
    public void mostrarInfo() {

        super.mostrarInfo();

        System.out.println("Límite de sobregiro: $" + String.format("%.2f", limiteSobregiro));
        System.out.println("Comisión por sobregiro: " + porcentajeComisionSobregiro + "%");
    }

}