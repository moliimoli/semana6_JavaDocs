/**
 * Clase principal para probar la funcionalidad del Banco y las Cuentas Corrientes.
 * 
 * Autor: Scarlett Molina Diaz
 * Versión: 1B-20/09/2025
 */
public class MainBanco {

    /**
     * Método principal que crea cuentas y realiza transferencias.
     * 
     * @param args Argumentos de línea de comando (no se usan).
     */
    public static void main(String[] args) {
        // Crear un banco
        Banco banco = new Banco();

        // Crear cuentas
        banco.crearCuenta("123", 1000.0);
        banco.crearCuenta("456", 500.0);

        // Consultar saldos iniciales
        System.out.println("Saldo cuenta 123: " + banco.consultarSaldo("123"));
        System.out.println("Saldo cuenta 456: " + banco.consultarSaldo("456"));

        // Realizar transferencia
        banco.transferencia("123", "456", 200.0);

        // Consultar saldos finales
        System.out.println("Saldo cuenta 123 después de transferencia: " + banco.consultarSaldo("123"));
        System.out.println("Saldo cuenta 456 después de transferencia: " + banco.consultarSaldo("456"));
    }
}
