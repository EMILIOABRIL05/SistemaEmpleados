package vista;

import dao.AsistenciaDAO;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import util.RelojThread;

public class FormRegistroAsistencia extends JFrame {
    private JTextField txtCedula;
    private JLabel lblHoraActual;
    private JButton btnRegistrarEntrada;
    private JButton btnRegistrarSalida;
    private JButton btnVolver;
    private RelojThread reloj;

    public FormRegistroAsistencia() {
        initComponents();
        reloj = new RelojThread(lblHoraActual);
        reloj.start();
    }

    private void initComponents() {
        setTitle("Registro de asistencia");
        setSize(430, 240);
        setLocationRelativeTo(null);
        JPanel p = new JPanel(new GridLayout(5, 2, 8, 8));
        txtCedula = new JTextField();
        lblHoraActual = new JLabel("00:00:00");
        btnRegistrarEntrada = new JButton("Registrar entrada");
        btnRegistrarSalida = new JButton("Registrar salida");
        btnVolver = new JButton("Volver");
        p.add(new JLabel("Cedula:")); p.add(txtCedula);
        p.add(new JLabel("Hora actual:")); p.add(lblHoraActual);
        p.add(btnRegistrarEntrada); p.add(btnRegistrarSalida);
        p.add(btnVolver); p.add(new JLabel(""));
        add(p);
        btnRegistrarEntrada.addActionListener(e -> registrarEntrada());
        btnRegistrarSalida.addActionListener(e -> registrarSalida());
        btnVolver.addActionListener(e -> cerrar());
    }

    private void registrarEntrada() {
        boolean ok = new AsistenciaDAO().registrarEntrada(txtCedula.getText().trim());
        JOptionPane.showMessageDialog(this, ok ? "Entrada registrada." : "No se pudo registrar entrada. Revise cedula o doble entrada.");
    }

    private void registrarSalida() {
        boolean ok = new AsistenciaDAO().registrarSalida(txtCedula.getText().trim());
        JOptionPane.showMessageDialog(this, ok ? "Salida registrada." : "No se pudo registrar salida. Revise entrada, cedula o doble salida.");
    }

    private void cerrar() {
        if (reloj != null) reloj.detener();
        dispose();
    }
}
