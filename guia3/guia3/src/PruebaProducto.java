// Excepción que hereda de RuntimeException (Unchecked) [cite: 28]
class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Producto {
    public Producto(double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException("Precio inválido."); // [cite: 28]
        }
    }
}

public class PruebaProducto {
    public static void main(String[] args) {
        // Al ser unchecked, el compilador no obliga a usar try/catch [cite: 27, 29]
        Producto prod = new Producto(-5.0); 
    }
}