public class CuentaAhorro {

    private double saldo;
    private String titular;

    public CuentaAhorro(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public void ingresar(double cantidad) {
        if (cantidad > 0) {
            this.saldo += cantidad;
        }
    }

    public double retirar(double cantidad) {
        if (cantidad <= saldo) {
            this.saldo -= cantidad;
        }
        return this.saldo;
    }

    public double getSaldo() {
        return this.saldo;
    }

    @Deprecated
    public void resetearCuenta() {
        this.saldo = 0;
    }
}
