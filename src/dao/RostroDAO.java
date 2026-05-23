package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.RostroEmpleado;

public class RostroDAO {
    public boolean registrarRostro(int estId, String rutaCarpeta, String rutaModelo, int cantidadMuestras) {
        String sql = "INSERT INTO rostros_empleados (estId, rosRutaCarpeta, rosRutaModelo, rosCantidadMuestras, rosActivo) "
                + "VALUES (?,?,?,?,1) ON DUPLICATE KEY UPDATE rosRutaCarpeta=VALUES(rosRutaCarpeta), rosRutaModelo=VALUES(rosRutaModelo), "
                + "rosCantidadMuestras=VALUES(rosCantidadMuestras), rosFechaRegistro=CURRENT_TIMESTAMP, rosActivo=1";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            ps.setString(2, rutaCarpeta);
            ps.setString(3, rutaModelo);
            ps.setInt(4, cantidadMuestras);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error registrar rostro: " + ex.getMessage());
            return false;
        }
    }

    public RostroEmpleado obtenerRostroPorEmpleado(int estId) {
        String sql = "SELECT * FROM rostros_empleados WHERE estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException ex) {
            System.err.println("Error obtener rostro: " + ex.getMessage());
            return null;
        }
    }

    public List<RostroEmpleado> obtenerRostrosActivos() {
        List<RostroEmpleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM rostros_empleados WHERE rosActivo=1";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            System.err.println("Error rostros activos: " + ex.getMessage());
        }
        return lista;
    }

    public boolean desactivarRostro(int estId) {
        String sql = "UPDATE rostros_empleados SET rosActivo=0 WHERE estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error desactivar rostro: " + ex.getMessage());
            return false;
        }
    }

    public boolean actualizarCantidadMuestras(int estId, int cantidadMuestras) {
        String sql = "UPDATE rostros_empleados SET rosCantidadMuestras=? WHERE estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, cantidadMuestras);
            ps.setInt(2, estId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error muestras rostro: " + ex.getMessage());
            return false;
        }
    }

    private RostroEmpleado mapear(ResultSet rs) throws SQLException {
        return new RostroEmpleado(rs.getInt("rosId"), rs.getInt("estId"), rs.getString("rosRutaCarpeta"),
                rs.getString("rosRutaModelo"), rs.getInt("rosCantidadMuestras"),
                rs.getTimestamp("rosFechaRegistro"), rs.getBoolean("rosActivo"));
    }
}
