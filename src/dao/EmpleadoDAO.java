package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import modelo.Empleado;

public class EmpleadoDAO {
    public List<Empleado> listarEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleados WHERE estActivo=1 ORDER BY estApellido, estNombre";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        } catch (SQLException ex) {
            System.err.println("Error listar empleados: " + ex.getMessage());
        }
        return lista;
    }

    public Empleado buscarPorCedula(String cedula) {
        String sql = "SELECT * FROM empleados WHERE estCedula=? AND estActivo=1";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException ex) {
            System.err.println("Error buscar empleado: " + ex.getMessage());
            return null;
        }
    }

    public Empleado buscarPorId(int estId) {
        String sql = "SELECT * FROM empleados WHERE estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException ex) {
            System.err.println("Error buscar empleado id: " + ex.getMessage());
            return null;
        }
    }

    public boolean insertarEmpleado(String cedula, String nombre, String apellido, String telefono,
            String departamento, String tipo, BigDecimal sueldoBase, BigDecimal tarifaHora,
            Date fechaIngreso, String contrasena, String rol) {
        String sqlUsuario = "INSERT INTO usuarios (usuCedula, usuContrasena, usuRol, usuActivo) VALUES (?,?,?,1)";
        String sqlEmpleado = "INSERT INTO empleados (usuId, estCedula, estNombre, estApellido, estTelefono, estDepartamento, estTipo, estSueldoBase, estTarifaHora, estFechaIngreso, estActivo) VALUES (?,?,?,?,?,?,?,?,?,?,1)";
        try (Connection cn = ConexionDB.conectar()) {
            cn.setAutoCommit(false);
            try (PreparedStatement psU = cn.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
                psU.setString(1, cedula);
                psU.setString(2, contrasena);
                psU.setString(3, rol);
                psU.executeUpdate();
                try (ResultSet keys = psU.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("No se genero usuario");
                    int usuId = keys.getInt(1);
                    try (PreparedStatement psE = cn.prepareStatement(sqlEmpleado)) {
                        psE.setInt(1, usuId);
                        psE.setString(2, cedula);
                        psE.setString(3, nombre);
                        psE.setString(4, apellido);
                        psE.setString(5, telefono);
                        psE.setString(6, departamento);
                        psE.setString(7, tipo);
                        psE.setBigDecimal(8, sueldoBase);
                        psE.setBigDecimal(9, tarifaHora);
                        psE.setDate(10, fechaIngreso);
                        psE.executeUpdate();
                    }
                }
                cn.commit();
                return true;
            } catch (SQLException ex) {
                cn.rollback();
                System.err.println("Error insertar empleado: " + ex.getMessage());
                return false;
            } finally {
                cn.setAutoCommit(true);
            }
        } catch (SQLException ex) {
            System.err.println("Error conexion insertar empleado: " + ex.getMessage());
            return false;
        }
    }

    public boolean actualizarEmpleado(Empleado e) {
        String sql = "UPDATE empleados SET estNombre=?, estApellido=?, estTelefono=?, estDepartamento=?, estTipo=?, estSueldoBase=?, estTarifaHora=? WHERE estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, e.getEstNombre());
            ps.setString(2, e.getEstApellido());
            ps.setString(3, e.getEstTelefono());
            ps.setString(4, e.getEstDepartamento());
            ps.setString(5, e.getEstTipo());
            ps.setBigDecimal(6, e.getEstSueldoBase());
            ps.setBigDecimal(7, e.getEstTarifaHora());
            ps.setInt(8, e.getEstId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizar empleado: " + ex.getMessage());
            return false;
        }
    }

    public boolean desactivarEmpleado(int estId) {
        String sql = "UPDATE empleados e INNER JOIN usuarios u ON e.usuId=u.usuId SET e.estActivo=0, u.usuActivo=0 WHERE e.estId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error desactivar empleado: " + ex.getMessage());
            return false;
        }
    }

    public boolean verificarCedulaExiste(String cedula) {
        return buscarPorCedula(cedula) != null;
    }

    private Empleado mapear(ResultSet rs) throws SQLException {
        return new Empleado(rs.getInt("estId"), rs.getInt("usuId"), rs.getString("estCedula"),
                rs.getString("estNombre"), rs.getString("estApellido"), rs.getString("estTelefono"),
                rs.getString("estDepartamento"), rs.getString("estTipo"), rs.getBigDecimal("estSueldoBase"),
                rs.getBigDecimal("estTarifaHora"), rs.getDate("estFechaIngreso"), rs.getBoolean("estActivo"));
    }
}
