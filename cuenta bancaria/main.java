import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("     SISTEMA BANCARIO SIMPLE");
        System.out.println("=================================");

        try {
            System.out.print("Ingrese el depósito inicial: S/ ");
            double inicial = lector.nextDouble();

            CuentaBancaria miCuenta = new CuentaBancaria(inicial);

            System.out.println("\nCuenta creada exitosamente.");
            System.out.println("Número de cuenta: " + miCuenta.getIdCuenta());

            boolean salir = false;

            while (!salir) {
                System.out.println("\n----------- MENÚ -----------");
                System.out.println("Saldo actual: S/ " + miCuenta.getSaldo());
                System.out.println("1. Depositar");
                System.out.println("2. Retirar");
                System.out.println("3. Consultar saldo");
                System.out.println("4. Salir");
                System.out.print("Seleccione una opción: ");

                int opcion = lector.nextInt();

                try {
                    switch (opcion) {
                        case 1:
                            System.out.print("Ingrese monto a depositar: S/ ");
                            double deposito = lector.nextDouble();
                            miCuenta.depositar(deposito);
                            System.out.println("Depósito realizado correctamente.");
                            break;

                        case 2:
                            System.out.print("Ingrese monto a retirar: S/ ");
                            double retiro = lector.nextDouble();
                            miCuenta.retirar(retiro);
                            System.out.println("Retiro realizado correctamente.");
                            break;

                        case 3:
                            System.out.println("Saldo disponible: S/ " + miCuenta.getSaldo());
                            break;

                        case 4:
                            salir = true;
                            System.out.println("Gracias por usar el sistema bancario.");
                            break;

                        default:
                            System.out.println("Opción inválida. Intente nuevamente.");
                    }

                } catch (Exception e) {
                    System.out.println("ERROR: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            System.out.println("No se pudo crear la cuenta: " + e.getMessage());
        }

        System.out.println("\nTotal de cuentas creadas: " + CuentaBancaria.getTotalCuentas());
        lector.close();
    }
}