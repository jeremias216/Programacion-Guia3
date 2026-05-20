public class PruebaMultiCatch {
    public static void main(String[] args) {
        String entrada = "0"; 

        try {
            int numero = Integer.parseInt(entrada); // [cite: 11]
            int division = 100 / numero; // [cite: 11]
        } catch (NumberFormatException | ArithmeticException e) { // [cite: 12, 13]
            // Captura ambas excepciones en un solo bloque [cite: 10]
            System.out.println("Error de cálculo o conversión"); // [cite: 13]
        }
    }
}