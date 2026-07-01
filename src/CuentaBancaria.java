public abstract class CuentaBancaria {

    // Atributos
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private double tasaInteres;

    // Constructor
    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {

        this.numeroCuenta = numeroCuenta;
        this.titular = titular;

        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            System.out.println("Error: El saldo inicial no puede ser negativo.");
            this.saldo = 0;
        }

        if (tasaInteres >= 0) {
            this.tasaInteres = tasaInteres;
        } else {
            System.out.println("Error: La tasa de interés no puede ser negativa.");
            this.tasaInteres = 0;
        }
    }

    // Getters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    // Setter
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Metodos
    public void depositar(double monto) {

        if (monto > 0) {
            saldo = saldo + monto;

            System.out.println("Depósito realizado correctamente.");
            System.out.println("Monto depositado: $" + String.format("%.2f", monto));
            System.out.println("Nuevo saldo: $" + String.format("%.2f", saldo));

        } else {
            System.out.println("Error: El monto debe ser mayor que cero.");
        }

    }

    public void aplicarInteres() {

        double interes;

        interes = saldo * (tasaInteres / 100);

        saldo = saldo + interes;

        System.out.println("Interés generado: $" + String.format("%.2f", interes));
    }

    public void mostrarInfo() {

        System.out.println("--------------------------------");
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: $" + String.format("%.2f", saldo));
        System.out.println("Tasa de interés: " + tasaInteres + "%");
    }

    // Metodo abstracto
    public abstract void retirar(double monto);

}