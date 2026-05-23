package vista;

import dao.AsistenciaDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Asistencia;

public class FormConsultaAsistencia extends JFrame {
    private JTextField txtCedula;
    private JTextField txtFecha;
    private JButton btnConsultar;
    private JTable tablaConsulta;
    private JButton btnVolver;

    public FormConsultaAsistencia() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Consulta asistencia");
        setSize(850, 360);
        setLocationRelativeTo(null);
        txtCedula = new JTextField(10);
        txtFecha = new JTextField(10);
        btnConsultar = new JButton("Consultar");
        btnVolver = new JButton("Volver");
        tablaConsulta = new JTable();
        JPanel arriba = new JPanel(new FlowLayout());
        arriba.add(new JLabel("Cedula:")); arriba.add(txtCedula);
        arriba.add(new JLabel("Fecha yyyy-mm-dd:")); arriba.add(txtFecha);
        arriba.add(btnConsultar); arriba.add(btnVolver);
        add(arriba, BorderLayout.NORTH);
        add(new JScrollPane(tablaConsulta), BorderLayout.CENTER);
        btnConsultar.addActionListener(e -> consultar());
        btnVolver.addActionListener(e -> dispose());
    }

    private void consultar() {
        try {
            Asistencia a = new AsistenciaDAO().consultarPorCedulaYFecha(txtCedula.getText().trim(), Date.valueOf(txtFecha.getText().trim()));
            DefaultTableModel m = new DefaultTableModel(new Object[]{"Fecha","Entrada","Salida","Jornada","Atraso","Salida anticipada","Descuento","Horas"}, 0);
            if (a != null) {
                m.addRow(new Object[]{a.getAsiFecha(), a.getAsiHoraEntrada(), a.getAsiHoraSalida(), a.getAsiJornada(), a.getAsiMinutosAtraso(), a.getAsiMinutosSalidaAnticipada(), a.getAsiDescuentoTotal(), a.getAsiHorasTrabajadas()});
            }
            tablaConsulta.setModel(m);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Use fecha con formato yyyy-mm-dd.");
        }
    }
}
