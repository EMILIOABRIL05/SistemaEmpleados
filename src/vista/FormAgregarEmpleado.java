package vista;

import dao.EmpleadoDAO;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FormAgregarEmpleado extends JFrame {
    private JTextField txtCedula, txtNombre, txtApellido, txtContrasena, txtDepartamento, txtTelefono;
    private JComboBox<String> cmbRol, cmbTipoEmpleado;
    private JButton btnGuardar, btnCancelar;
    private final FormGestionEmpleados padre;

    public FormAgregarEmpleado(FormGestionEmpleados padre) {
        this.padre = padre;
        initComponents();
    }

    private void initComponents() {
        setTitle("Agregar empleado");
        setSize(430, 360);
        setLocationRelativeTo(null);
        JPanel p = new JPanel(new GridLayout(9, 2, 6, 6));
        txtCedula = new JTextField(); txtNombre = new JTextField(); txtApellido = new JTextField();
        txtContrasena = new JTextField(); txtDepartamento = new JTextField(); txtTelefono = new JTextField();
        cmbRol = new JComboBox<>(new String[]{"empleado","administrador"});
        cmbTipoEmpleado = new JComboBox<>(new String[]{"tiempo_completo","tiempo_parcial"});
        btnGuardar = new JButton("Guardar"); btnCancelar = new JButton("Cancelar");
        p.add(new JLabel("Cedula:")); p.add(txtCedula);
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Apellido:")); p.add(txtApellido);
        p.add(new JLabel("Contrasena:")); p.add(txtContrasena);
        p.add(new JLabel("Rol:")); p.add(cmbRol);
        p.add(new JLabel("Tipo:")); p.add(cmbTipoEmpleado);
        p.add(new JLabel("Departamento:")); p.add(txtDepartamento);
        p.add(new JLabel("Telefono:")); p.add(txtTelefono);
        p.add(btnGuardar); p.add(btnCancelar);
        add(p);
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardar() {
        String tipo = cmbTipoEmpleado.getSelectedItem().toString();
        BigDecimal sueldo = "tiempo_completo".equals(tipo) ? new BigDecimal("1500.00") : BigDecimal.ZERO;
        BigDecimal tarifa = "tiempo_parcial".equals(tipo) ? new BigDecimal("5.00") : BigDecimal.ZERO;
        boolean ok = new EmpleadoDAO().insertarEmpleado(txtCedula.getText().trim(), txtNombre.getText().trim(), txtApellido.getText().trim(),
                txtTelefono.getText().trim(), txtDepartamento.getText().trim(), tipo, sueldo, tarifa,
                Date.valueOf(LocalDate.now()), txtContrasena.getText(), cmbRol.getSelectedItem().toString());
        JOptionPane.showMessageDialog(this, ok ? "Empleado guardado." : "No se pudo guardar.");
        if (ok) { padre.cargarEmpleados(); dispose(); }
    }
}
