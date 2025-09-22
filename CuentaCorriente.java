/**
 * Representa una cuenta corriente bancaria.
 * Autor: Scarlett Molina Diaz
 * Versión: 1B-20/09/2025
 */
public class CuentaCorriente {
    private String numeroCuenta;
    private double saldo;

    /**
     * Crea una cuenta corriente con número y saldo inicial.
     * 
     * @param numeroCuenta Número único de la cuenta.
     * @param saldo Saldo inicial de la cuenta.
     */
    public CuentaCorriente(String numeroCuenta, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    /**
     * Devuelve el saldo actual de la cuenta.
     * 
     * @return Saldo actual.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Abona un monto a la cuenta.
     * 
     * @param monto Cantidad a abonar.
     */
    public void abonar(double monto) {
        saldo += monto;
    }

    /**
     * Debita un monto de la cuenta.
     * 
     * @param monto Cantidad a debitar.
     */
    public void debitar(double monto) {
        saldo -= monto;
    }
}
