public class RegistroUsuarios {
    public static void main(String[] args) {
        try {
            // Intento de registrar un usuario con edad inválida [cite: 19]
            registrarUsuario("Carlos", -1); 
        } catch (IllegalArgumentException e) { // [cite: 19]
            System.out.println("Excepción capturada: " + e.getMessage());
        }
    }

    public static void registrarUsuario(String nombre, int edad) {
        // Validación de entradas [cite: 16]
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío."); // [cite: 16]
        }
        if (edad < 0) {
            // Uso de mensaje explícito [cite: 18]
            throw new IllegalArgumentException("La edad no puede ser negativa."); // [cite: 16, 18]
        }
        System.out.println("Usuario " + nombre + " registrado con éxito.");
    }
}