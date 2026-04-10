void main(String[] args) {
    CuentaAhorro miCuenta = new CuentaAhorro("David Moral", 1000.0);

    System.out.println("Saldo inicial: " + miCuenta.getSaldo());

    miCuenta.ingresar(500.0);
    System.out.println("Saldo tras ingresar 500: " + miCuenta.getSaldo());

    miCuenta.retirar(200.0);
    System.out.println("Saldo tras retirar 200: " + miCuenta.getSaldo());

    miCuenta.resetearCuenta();
    System.out.println("Saldo tras resetear: " + miCuenta.getSaldo());
}
