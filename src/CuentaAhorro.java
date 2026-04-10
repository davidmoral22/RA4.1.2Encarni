/**
 * Clase que gestiona una cuenta bancaria de ahorros.
 * * @author David Moral
 * @version 1.0
 * @since 2026-04-10
 * @serial campo_saldo Descripción del saldo almacenado
 */
public class CuentaAhorro {

    private double saldo;
    private String titular;

    /**
     * Constructor para inicializar la cuenta.
     * * @param titular Nombre del dueño de la cuenta.
     * @param saldoInicial Dinero con el que se empieza.
     */
    public CuentaAhorro(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    /**
     * Ingresa dinero en la cuenta.
     * * @param cantidad Cuánto dinero quieres meter.
     */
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
