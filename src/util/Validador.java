package util;

public class Validador {
    public static boolean textoVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    public static boolean cedulaValida(String cedula) {
        return cedula != null && cedula.matches("\\d{10}");
    }

    public static boolean enteroValido(String valor) {
        try {
            Integer.parseInt(valor);
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }
}
