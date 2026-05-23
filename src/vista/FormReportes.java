package vista;

import controlador.ReporteManager;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FormReportes extends JFrame {
    private JTextField txtCedula;
    private JComboBox<String> cmbTipoReporte;
    private JComboBox<String> cmbMes;
    private JTextField txtAnio;
    private JButton btnGenerar;
    private JButton btnVolver;

    public FormReportes() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Reportes");
        setSize(420, 260);
        setLocationRelativeTo(null);
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        txtCedula = new JTextField();
        cmbTipoReporte = new JComboBox<>(new String[]{"tiempo_completo","tiempo_parcial"});
        cmbMes = new JComboBox<>(new String[]{"1","2","3","4","5","6","7","8","9","10","11","12"});
        txtAnio = new JTextField("2026");
        btnGenerar = new JButton("Generar");
        btnVolver = new JButton("Volver");
        p.add(new JLabel("Cedula:")); p.add(txtCedula);
        p.add(new JLabel("Tipo reporte:")); p.add(cmbTipoReporte);
        p.add(new JLabel("Mes:")); p.add(cmbMes);
        p.add(new JLabel("Anio:")); p.add(txtAnio);
        p.add(btnGenerar); p.add(btnVolver);
        add(p);
        btnGenerar.addActionListener(e -> generar());
        btnVolver.addActionListener(e -> dispose());
    }

    private void generar() {
        try {
            int mes = Integer.parseInt(cmbMes.getSelectedItem().toString());
            int anio = Integer.parseInt(txtAnio.getText().trim());
            ReporteManager rm = new ReporteManager();
            if ("tiempo_completo".equals(cmbTipoReporte.getSelectedItem().toString())) {
                rm.generarReporteTiempoCompleto(txtCedula.getText().trim(), mes, anio);
            } else {
                rm.generarReporteTiempoParcial(txtCedula.getText().trim(), mes, anio);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Anio invalido.");
        }
    }
}
