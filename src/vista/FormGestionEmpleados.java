package vista;

import dao.EmpleadoDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;

public class FormGestionEmpleados extends JFrame {
    private JTable tablaEmpleados;
    private JButton btnAgregar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnActualizar;
    private JButton btnVolver;
    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();

    public FormGestionEmpleados() {
        initComponents();
        cargarEmpleados();
    }

    private void initComponents() {
        setTitle("Gestion de empleados");
        setSize(850, 420);
        setLocationRelativeTo(null);
        tablaEmpleados = new JTable();
        btnAgregar = new JButton("Agregar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar");
        btnVolver = new JButton("Volver");
        JPanel botones = new JPanel(new FlowLayout());
        botones.add(btnAgregar); botones.add(btnEditar); botones.add(btnEliminar); botones.add(btnActualizar); botones.add(btnVolver);
        add(new JScrollPane(tablaEmpleados), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        btnAgregar.addActionListener(e -> new FormAgregarEmpleado(this).setVisible(true));
        btnEditar.addActionListener(e -> editarSeleccionado());
        btnEliminar.addActionListener(e -> eliminarSeleccionado());
        btnActualizar.addActionListener(e -> cargarEmpleados());
        btnVolver.addActionListener(e -> dispose());
    }

    public void cargarEmpleados() {
        DefaultTableModel modelo = new DefaultTableModel(new Object[]{"ID","Cedula","Nombre","Apellido","Telefono","Departamento","Tipo","Sueldo","Tarifa"}, 0);
        for (Empleado e : empleadoDAO.listarEmpleados()) {
            modelo.addRow(new Object[]{e.getEstId(), e.getEstCedula(), e.getEstNombre(), e.getEstApellido(), e.getEstTelefono(), e.getEstDepartamento(), e.getEstTipo(), e.getEstSueldoBase(), e.getEstTarifaHora()});
        }
        tablaEmpleados.setModel(modelo);
    }

    private void editarSeleccionado() {
        int fila = tablaEmpleados.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado.");
            return;
        }
        int estId = Integer.parseInt(tablaEmpleados.getValueAt(fila, 0).toString());
        new FormEditarEmpleado(this, estId).setVisible(true);
    }

    private void eliminarSeleccionado() {
        int fila = tablaEmpleados.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado.");
            return;
        }
        int estId = Integer.parseInt(tablaEmpleados.getValueAt(fila, 0).toString());
        if (JOptionPane.showConfirmDialog(this, "Desea desactivar este empleado?") == JOptionPane.YES_OPTION) {
            empleadoDAO.desactivarEmpleado(estId);
            cargarEmpleados();
        }
    }
}
