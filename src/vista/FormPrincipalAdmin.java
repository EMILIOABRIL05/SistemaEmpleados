package vista;

import controlador.Sesion;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class FormPrincipalAdmin extends JFrame {
    private JButton btnGestionEmpleados;
    private JButton btnRegistroAsistencia;
    private JButton btnConsultaAsistencia;
    private JButton btnReportes;
    private JButton btnRegistroRostro;
    private JButton btnCerrarSesion;

    public FormPrincipalAdmin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Menu administrador");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 320);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(6, 1, 8, 8));
        btnGestionEmpleados = new JButton("Gestion empleados");
        btnRegistroAsistencia = new JButton("Registro asistencia");
        btnConsultaAsistencia = new JButton("Consulta asistencia");
        btnReportes = new JButton("Reportes");
        btnRegistroRostro = new JButton("Registro rostro");
        btnCerrarSesion = new JButton("Cerrar sesion");
        panel.add(btnGestionEmpleados); panel.add(btnRegistroAsistencia); panel.add(btnConsultaAsistencia);
        panel.add(btnReportes); panel.add(btnRegistroRostro); panel.add(btnCerrarSesion);
        add(panel);
        btnGestionEmpleados.addActionListener(e -> new FormGestionEmpleados().setVisible(true));
        btnRegistroAsistencia.addActionListener(e -> new FormRegistroAsistencia().setVisible(true));
        btnConsultaAsistencia.addActionListener(e -> new FormConsultaAsistencia().setVisible(true));
        btnReportes.addActionListener(e -> new FormReportes().setVisible(true));
        btnRegistroRostro.addActionListener(e -> new FormRegistroRostro().setVisible(true));
        btnCerrarSesion.addActionListener(e -> { Sesion.limpiarSesion(); new FormLogin().setVisible(true); dispose(); });
    }
}
