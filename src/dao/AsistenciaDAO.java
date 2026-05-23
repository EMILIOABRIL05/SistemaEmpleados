package dao;

import controlador.CalculadoraDescuentos;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import modelo.Asistencia;
import modelo.Empleado;

public class AsistenciaDAO {
    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private final CalculadoraDescuentos calculadora = new CalculadoraDescuentos();

    public boolean registrarEntrada(String cedula) {
        Empleado empleado = empleadoDAO.buscarPorCedula(cedula);
        if (empleado == null || existeRegistroHoy(empleado.getEstId())) return false;
        LocalTime ahora = LocalTime.now();
        int atraso = calculadora.calcularMinutosAtraso(ahora);
        BigDecimal descuento = calculadora.calcularDescuento(atraso);
        String jornada = ahora.isAfter(LocalTime.of(12, 0)) ? "tarde" : "completa";
        String sql = "INSERT INTO asistencias (estId, asiFecha, asiHoraEntrada, asiJornada, asiMinutosAtraso, asiDescuentoTotal) VALUES (?,?,?,?,?,?)";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, empleado.getEstId());
            ps.setDate(2, Date.valueOf(LocalDate.now()));
            ps.setTime(3, Time.valueOf(ahora));
            ps.setString(4, jornada);
            ps.setInt(5, atraso);
            ps.setBigDecimal(6, descuento);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next() && atraso > 0) insertarDescuento(cn, rs.getInt(1), "atraso", atraso, descuento);
            }
            return true;
        } catch (SQLException ex) {
            System.err.println("Error registrar entrada: " + ex.getMessage());
            return false;
        }
    }

    public boolean registrarSalida(String cedula) {
        Empleado empleado = empleadoDAO.buscarPorCedula(cedula);
        if (empleado == null) return false;
        Asistencia asistencia = obtenerAsistenciaHoy(empleado.getEstId());
        if (asistencia == null || asistencia.getAsiHoraSalida() != null) return false;
        LocalTime entrada = asistencia.getAsiHoraEntrada().toLocalTime();
        LocalTime salida = LocalTime.now();
        int salidaAnticipada = calculadora.calcularMinutosSalidaAnticipada(salida, empleado.getEstTipo(), entrada);
        BigDecimal descuentoSalida = calculadora.calcularDescuento(salidaAnticipada);
        BigDecimal total = asistencia.getAsiDescuentoTotal().add(descuentoSalida);
        BigDecimal horas = calculadora.calcularHorasTrabajadas(entrada, salida);
        String sql = "UPDATE asistencias SET asiHoraSalida=?, asiMinutosSalidaAnticipada=?, asiDescuentoTotal=?, asiHorasTrabajadas=? WHERE asiId=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setTime(1, Time.valueOf(salida));
            ps.setInt(2, salidaAnticipada);
            ps.setBigDecimal(3, total);
            ps.setBigDecimal(4, horas);
            ps.setInt(5, asistencia.getAsiId());
            int ok = ps.executeUpdate();
            if (ok > 0 && salidaAnticipada > 0) insertarDescuento(cn, asistencia.getAsiId(), "salida_anticipada", salidaAnticipada, descuentoSalida);
            return ok > 0;
        } catch (SQLException ex) {
            System.err.println("Error registrar salida: " + ex.getMessage());
            return false;
        }
    }

    public boolean existeRegistroHoy(int estId) {
        return obtenerAsistenciaHoy(estId) != null;
    }

    public Asistencia obtenerAsistenciaHoy(int estId) {
        String sql = "SELECT * FROM asistencias WHERE estId=? AND asiFecha=CURDATE()";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, estId);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException ex) {
            System.err.println("Error asistencia hoy: " + ex.getMessage());
            return null;
        }
    }

    public List<Asistencia> obtenerAsistenciasPorEmpleado(String cedula) {
        List<Asistencia> lista = new ArrayList<>();
        String sql = "SELECT a.* FROM asistencias a INNER JOIN empleados e ON a.estId=e.estId WHERE e.estCedula=? ORDER BY a.asiFecha DESC";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cedula);
            try (ResultSet rs = ps.executeQuery()) { while (rs.next()) lista.add(mapear(rs)); }
        } catch (SQLException ex) {
            System.err.println("Error listar asistencias: " + ex.getMessage());
        }
        return lista;
    }

    public Asistencia consultarPorCedulaYFecha(String cedula, Date fecha) {
        String sql = "SELECT a.* FROM asistencias a INNER JOIN empleados e ON a.estId=e.estId WHERE e.estCedula=? AND a.asiFecha=?";
        try (Connection cn = ConexionDB.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, cedula);
            ps.setDate(2, fecha);
            try (ResultSet rs = ps.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException ex) {
            System.err.println("Error consultar asistencia: " + ex.getMessage());
            return null;
        }
    }

    private void insertarDescuento(Connection cn, int asiId, String tipo, int minutos, BigDecimal valor) throws SQLException {
        String sql = "INSERT INTO descuentos (asiId, desTipo, desMinutos, desValor, desDescripcion) VALUES (?,?,?,?,?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, asiId);
            ps.setString(2, tipo);
            ps.setInt(3, minutos);
            ps.setBigDecimal(4, valor);
            ps.setString(5, "Descuento por " + tipo.replace('_', ' '));
            ps.executeUpdate();
        }
    }

    private Asistencia mapear(ResultSet rs) throws SQLException {
        return new Asistencia(rs.getInt("asiId"), rs.getInt("estId"), rs.getDate("asiFecha"),
                rs.getTime("asiHoraEntrada"), rs.getTime("asiHoraSalida"), rs.getString("asiJornada"),
                rs.getInt("asiMinutosAtraso"), rs.getInt("asiMinutosSalidaAnticipada"),
                rs.getBigDecimal("asiDescuentoTotal"), rs.getBigDecimal("asiHorasTrabajadas"));
    }
}
