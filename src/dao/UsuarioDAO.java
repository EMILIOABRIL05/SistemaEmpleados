package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;

public class UsuarioDAO {
    public Usuario loginPorCedulaYContrasena(String cedula, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE usuCedula=? AND usuContrasena=? AND usuActivo=1";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cedula);
            ps.setString(2, contrasena);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException ex) {
            System.err.println("Error login: " + ex.getMessage());
            return null;
        }
    }

    public Usuario buscarPorCedula(String cedula) {
        String sql = "SELECT * FROM usuarios WHERE usuCedula=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException ex) {
            System.err.println("Error buscar usuario: " + ex.getMessage());
            return null;
        }
    }

    public boolean validarCredenciales(String cedula, String contrasena) {
        return loginPorCedulaYContrasena(cedula, contrasena) != null;
    }

    public boolean validarUsuarioActivo(String cedula) {
        Usuario usuario = buscarPorCedula(cedula);
        return usuario != null && usuario.isUsuActivo();
    }

    public Usuario buscarUsuarioPorEmpleadoId(int estId) {
        String sql = "SELECT u.* FROM usuarios u INNER JOIN empleados e ON u.usuId=e.usuId WHERE e.estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        } catch (SQLException ex) {
            System.err.println("Error buscar usuario empleado: " + ex.getMessage());
            return null;
        }
    }

    static Usuario mapear(ResultSet rs) throws SQLException {
        return new Usuario(rs.getInt("usuId"), rs.getString("usuCedula"), rs.getString("usuContrasena"),
                rs.getString("usuRol"), rs.getBoolean("usuActivo"));
    }
}
