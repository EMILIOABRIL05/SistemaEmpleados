package controlador;

import modelo.Usuario;

public class Sesion {
    private static Usuario usuarioActual;

    public static void guardarUsuario(Usuario usuario) {
        usuarioActual = usuario;
    }

    public static Usuario obtenerUsuario() {
        return usuarioActual;
    }

    public static void limpiarSesion() {
        usuarioActual = null;
    }

    public static boolean esAdministrador() {
        return usuarioActual != null && "administrador".equals(usuarioActual.getUsuRol());
    }

    public static boolean esEmpleado() {
        return usuarioActual != null && "empleado".equals(usuarioActual.getUsuRol());
    }
}
