public class CuentaEmpresarial extends CuentaBancaria {

    // Atributos
    private String nombreEmpresa;
    private String RUT;
    private double comisionRetiro;

    // Constructor
    public CuentaEmpresarial(String numeroCuenta,
                             String titular,
                             double saldoInicial,
                             String nombreEmpresa,
                             String RUT) {

        super(numeroCuenta, titular, saldoInicial, 1.5);

        if (saldoInicial >= 100000) {

            this.nombreEmpresa = nombreEmpresa;
            this.RUT = RUT;
            this.comisionRetiro = 2000;

        } else {

            System.out.println("Error: El saldo mínimo para abrir una cuenta empresarial es $100000.");

        }

    }

    @Override
    public void retirar(double monto) {

        if ((monto + comisionRetiro) <= getSaldo()) {

            setSaldo(getSaldo() - monto);

            setSaldo(getSaldo() - comisionRetiro);

            System.out.println("Retiro exitoso.");
            System.out.println("Comisión por retiro: $" + String.format("%.2f", comisionRetiro));
            System.out.println("Nuevo saldo: $" + String.format("%.2f", getSaldo()));

        } else {

            System.out.println("Error: Saldo insuficiente.");

        }

    }

    @Override
    public void mostrarInfo() {

        super.mostrarInfo();

        System.out.println("Empresa: " + nombreEmpresa);
        System.out.println("RUT: " + RUT);
    }

}