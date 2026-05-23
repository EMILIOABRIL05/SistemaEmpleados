package vista;

import controlador.Sesion;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class FormPrincipalEmpleado extends JFrame {
    private JButton btnRegistrarAsistencia;
    private JButton btnConsultarAsistencia;
    private JButton btnCerrarSesion;

    public FormPrincipalEmpleado() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Menu empleado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(3, 1, 8, 8));
        btnRegistrarAsistencia = new JButton("Registrar asistencia");
        btnConsultarAsistencia = new JButton("Consultar asistencia");
        btnCerrarSesion = new JButton("Cerrar sesion");
        panel.add(btnRegistrarAsistencia); panel.add(btnConsultarAsistencia); panel.add(btnCerrarSesion);
        add(panel);
        btnRegistrarAsistencia.addActionListener(e -> new FormRegistroAsistencia().setVisible(true));
        btnConsultarAsistencia.addActionListener(e -> new FormConsultaAsistencia().setVisible(true));
        btnCerrarSesion.addActionListener(e -> { Sesion.limpiarSesion(); new FormLogin().setVisible(true); dispose(); });
    }
}
