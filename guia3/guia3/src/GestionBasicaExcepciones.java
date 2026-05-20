public class GestionBasicaExcepciones {
    public static void main(String[] args) {
        // Ejercicio 1.1: Intento de conversión de cadena a entero [cite: 4]
        try {
            String cadena = "abc";
            int numero = Integer.parseInt(cadena); // [cite: 4]
        } catch (NumberFormatException e) { // [cite: 5]
            // Imprime el mensaje y el nombre de la clase de la excepción [cite: 6]
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Clase: " + e.getClass().getName());
        }

        // Ejercicio 1.2: Llamada al método de división [cite: 8]
        ejecutarDivision();
    }

    public static void ejecutarDivision() {
        try {
            int resultado = 10 / 0; // Simula división por cero [cite: 8]
        } catch (ArithmeticException e) {
            System.out.println("Error: No se puede dividir por cero.");
        } finally {
            // Este bloque se ejecuta siempre [cite: 7, 9]
            System.out.println("Limpieza final");
        }
    }
}