// Excepción personalizada que hereda de Exception (Checked) [cite: 23]
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}

class CuentaBancaria {
    private double saldo = 1000.0;

    // Declara que puede lanzar la excepción en la firma del método [cite: 24]
    public void retirar(double monto) throws SaldoInsuficienteException {
        if (monto > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente."); // [cite: 25]
        }
        saldo -= monto;
    }
}

public class SistemaBancario {
    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria();
        try {
            cuenta.retirar(2000.0); // [cite: 26]
        } catch (SaldoInsuficienteException e) { // Manejo obligatorio [cite: 26]
            System.out.println("Error bancario: " + e.getMessage());
        }
    }
}