package vista;

import controlador.ReconocimientoFacialManager;
import controlador.Sesion;
import dao.UsuarioDAO;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import modelo.Usuario;

public class FormLogin extends JFrame {
    private JTextField txtCedula;
    private JPasswordField txtContrasena;
    private JButton btnIngresar;
    private JButton btnLoginRostro;
    private JButton btnSalir;
    private JLabel lblTitulo;

    public FormLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Sistema Empleados - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        lblTitulo = new JLabel("Ingreso al sistema");
        txtCedula = new JTextField();
        txtContrasena = new JPasswordField();
        btnIngresar = new JButton("Ingresar");
        btnLoginRostro = new JButton("Login rostro");
        btnSalir = new JButton("Salir");
        panel.add(lblTitulo); panel.add(new JLabel(""));
        panel.add(new JLabel("Cedula:")); panel.add(txtCedula);
        panel.add(new JLabel("Contrasena:")); panel.add(txtContrasena);
        panel.add(btnIngresar); panel.add(btnLoginRostro);
        panel.add(btnSalir); panel.add(new JLabel(""));
        add(panel);
        btnIngresar.addActionListener(e -> ingresar());
        btnLoginRostro.addActionListener(e -> loginRostro());
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void ingresar() {
        Usuario usuario = new UsuarioDAO().loginPorCedulaYContrasena(txtCedula.getText().trim(), new String(txtContrasena.getPassword()));
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Cedula o contrasena incorrecta, o usuario inactivo.");
            return;
        }
        Sesion.guardarUsuario(usuario);
        abrirPrincipal(usuario);
    }

    private void loginRostro() {
        ReconocimientoFacialManager manager = new ReconocimientoFacialManager();
        Usuario usuario = manager.autenticarPorRostro();
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "No se pudo autenticar por rostro. Puede usar el login normal.");
            return;
        }
        abrirPrincipal(usuario);
    }

    private void abrirPrincipal(Usuario usuario) {
        if ("administrador".equals(usuario.getUsuRol())) {
            new FormPrincipalAdmin().setVisible(true);
        } else {
            new FormPrincipalEmpleado().setVisible(true);
        }
        dispose();
    }
}
