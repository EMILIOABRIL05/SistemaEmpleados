package vista;

import dao.EmpleadoDAO;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import modelo.Empleado;

public class FormEditarEmpleado extends JFrame {
    private JTextField txtCedula, txtNombre, txtApellido, txtDepartamento, txtTelefono;
    private JComboBox<String> cmbTipoEmpleado;
    private JButton btnGuardar, btnCancelar;
    private final FormGestionEmpleados padre;
    private final Empleado empleado;

    public FormEditarEmpleado(FormGestionEmpleados padre, int estId) {
        this.padre = padre;
        this.empleado = new EmpleadoDAO().buscarPorId(estId);
        initComponents();
        cargarDatos();
    }

    private void initComponents() {
        setTitle("Editar empleado");
        setSize(420, 310);
        setLocationRelativeTo(null);
        JPanel p = new JPanel(new GridLayout(7, 2, 6, 6));
        txtCedula = new JTextField(); txtCedula.setEditable(false);
        txtNombre = new JTextField(); txtApellido = new JTextField(); txtDepartamento = new JTextField(); txtTelefono = new JTextField();
        cmbTipoEmpleado = new JComboBox<>(new String[]{"tiempo_completo","tiempo_parcial"});
        btnGuardar = new JButton("Guardar"); btnCancelar = new JButton("Cancelar");
        p.add(new JLabel("Cedula:")); p.add(txtCedula);
        p.add(new JLabel("Nombre:")); p.add(txtNombre);
        p.add(new JLabel("Apellido:")); p.add(txtApellido);
        p.add(new JLabel("Departamento:")); p.add(txtDepartamento);
        p.add(new JLabel("Telefono:")); p.add(txtTelefono);
        p.add(new JLabel("Tipo:")); p.add(cmbTipoEmpleado);
        p.add(btnGuardar); p.add(btnCancelar);
        add(p);
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void cargarDatos() {
        if (empleado == null) return;
        txtCedula.setText(empleado.getEstCedula());
        txtNombre.setText(empleado.getEstNombre());
        txtApellido.setText(empleado.getEstApellido());
        txtDepartamento.setText(empleado.getEstDepartamento());
        txtTelefono.setText(empleado.getEstTelefono());
        cmbTipoEmpleado.setSelectedItem(empleado.getEstTipo());
    }

    private void guardar() {
        String tipo = cmbTipoEmpleado.getSelectedItem().toString();
        empleado.setEstNombre(txtNombre.getText().trim());
        empleado.setEstApellido(txtApellido.getText().trim());
        empleado.setEstDepartamento(txtDepartamento.getText().trim());
        empleado.setEstTelefono(txtTelefono.getText().trim());
        empleado.setEstTipo(tipo);
        empleado.setEstSueldoBase("tiempo_completo".equals(tipo) ? new BigDecimal("1500.00") : BigDecimal.ZERO);
        empleado.setEstTarifaHora("tiempo_parcial".equals(tipo) ? new BigDecimal("5.00") : BigDecimal.ZERO);
        boolean ok = new EmpleadoDAO().actualizarEmpleado(empleado);
        JOptionPane.showMessageDialog(this, ok ? "Empleado actualizado." : "No se pudo actualizar.");
        if (ok) { padre.cargarEmpleados(); dispose(); }
    }
}
