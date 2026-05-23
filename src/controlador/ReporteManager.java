package controlador;

import dao.ConexionDB;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class ReporteManager {
    public void generarReporteTiempoCompleto(String cedula, int mes, int anio) {
        generar("reportes/ReporteTiempoCompleto.jrxml", cedula, mes, anio);
    }

    public void generarReporteTiempoParcial(String cedula, int mes, int anio) {
        generar("reportes/ReporteTiempoParcial.jrxml", cedula, mes, anio);
    }

    private void generar(String rutaJrxml, String cedula, int mes, int anio) {
        try (Connection cn = ConexionDB.conectar()) {
            Map<String, Object> parametros = new HashMap<>();
            parametros.put("cedula", cedula);
            parametros.put("mes", mes);
            parametros.put("anio", anio);
            String jasper = JasperCompileManager.compileReportToFile(rutaJrxml);
            JasperPrint print = JasperFillManager.fillReport(jasper, parametros, cn);
            JasperViewer.viewReport(print, false);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "No se pudo generar el reporte: " + ex.getMessage());
        }
    }
}
