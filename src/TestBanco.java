//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TestBanco {
    public static void main(String[] args) {

        CuentaAhorro ana = new CuentaAhorro(
                "AH001",
                "Ana Perez",
                50000,
                "2024-01-15"
        );

        CuentaCorriente luis = new CuentaCorriente(
                "CC001",
                "Luis Gomez",
                20000
        );

        CuentaEmpresarial empresa = new CuentaEmpresarial(
                "EM001",
                "Tech Solutions",
                200000,
                "Tech Solutions",
                "123456789-0"
        );

        CuentaAhorro maria = new CuentaAhorro(
                "AH002",
                "Maria Lopez",
                15000,
                "2024-02-01"
        );

        System.out.println("\n======  INFORMACIÓN INICIAL  ======");

        ana.mostrarInfo();
        System.out.println();

        luis.mostrarInfo();
        System.out.println();

        empresa.mostrarInfo();
        System.out.println();

        maria.mostrarInfo();


        System.out.println("\n====== OPERACIONES ======");

        System.out.println("\nAna deposita $10000");
        ana.depositar(10000);

        System.out.println("\nLuis retira $25000");
        luis.retirar(25000);

        System.out.println("\nTech Solutions retira $10000");
        empresa.retirar(10000);

        System.out.println("\nMaria intenta retirar $20000");
        maria.retirar(20000);

        System.out.println("\n===== APLICAR INTERESES =====");

        System.out.println("\nCuenta de Ana");
        ana.aplicarInteres();

        System.out.println("\nCuenta de Luis");
        luis.aplicarInteres();

        System.out.println("\nCuenta Empresarial");
        empresa.aplicarInteres();

        System.out.println("\nCuenta de Maria");
        maria.aplicarInteres();

        // Estado final

        System.out.println("\n===== ESTADO FINAL =====");

        ana.mostrarInfo();
        System.out.println();

        luis.mostrarInfo();
        System.out.println();

        empresa.mostrarInfo();
        System.out.println();

        maria.mostrarInfo();

        System.out.println("\n===== RESUMEN =====");

        int totalCuentas = 4;

        double saldoTotal = ana.getSaldo() +
                luis.getSaldo() +
                empresa.getSaldo() +
                maria.getSaldo();

        double promedio = saldoTotal / totalCuentas;

        CuentaBancaria mayorSaldo = ana;

        if (luis.getSaldo() > mayorSaldo.getSaldo()) {
            mayorSaldo = luis;
        }

        if (empresa.getSaldo() > mayorSaldo.getSaldo()) {
            mayorSaldo = empresa;
        }

        if (maria.getSaldo() > mayorSaldo.getSaldo()) {
            mayorSaldo = maria;
        }

        System.out.println("Total de cuentas: " + totalCuentas);
        System.out.println("Saldo total: $" + String.format("%.2f", saldoTotal));
        System.out.println("Promedio de saldo: $" + String.format("%.2f", promedio));

        System.out.println("\nCuenta con mayor saldo");

        System.out.println("Número: " + mayorSaldo.getNumeroCuenta());
        System.out.println("Titular: " + mayorSaldo.getTitular());
        System.out.println("Saldo: $" + String.format("%.2f", mayorSaldo.getSaldo()));

    }
}