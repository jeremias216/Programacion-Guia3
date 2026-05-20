import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorArchivos {
    public static void main(String[] args) {
        // El recurso se cierra automáticamente al finalizar el bloque [cite: 31]
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) { // [cite: 31]
            String linea;
            while ((linea = br.readLine()) != null) { // [cite: 31]
                System.out.println(linea);
            }
        } catch (IOException e) { // [cite: 31]
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}