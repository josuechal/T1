

class CuentaBancaria {

    private double saldo;
    private final int idCuenta;
    private static int contadorCuentas = 0;

    public CuentaBancaria(double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }

        this.saldo = saldoInicial;
        contadorCuentas++;
        this.idCuenta = contadorCuentas;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El depósito debe ser mayor a cero.");
        }

        saldo += monto;
    }

    public void retirar(double monto) throws Exception {
        if (monto <= 0) {
            throw new IllegalArgumentException("El retiro debe ser mayor a cero.");
        }

        if (monto > saldo) {
            throw new Exception("Fondos insuficientes. Saldo actual: S/ " + saldo);
        }

        saldo -= monto;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getIdCuenta() {
        return idCuenta;
    }

    public static int getTotalCuentas() {
        return contadorCuentas;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public static int getContadorCuentas() {
        return contadorCuentas;
    }

    public static void setContadorCuentas(int contadorCuentas) {
        CuentaBancaria.contadorCuentas = contadorCuentas;
    }
}

