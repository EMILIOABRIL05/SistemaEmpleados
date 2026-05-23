# Instrucciones para NetBeans GUI Builder

El proyecto ya incluye clases Swing funcionales. Si el docente exige `New File -> Swing GUI Forms -> JFrame Form`, crea estos JFrame con el mismo paquete `vista` y los mismos nombres de variables.

## FormLogin
- `txtCedula`: JTextField
- `txtContrasena`: JPasswordField
- `btnIngresar`: JButton, evento llama `ingresar()`
- `btnLoginRostro`: JButton, evento llama `loginRostro()`
- `btnSalir`: JButton, evento `System.exit(0)`
- `lblTitulo`: JLabel

## FormPrincipalAdmin
- Botones: `btnGestionEmpleados`, `btnRegistroAsistencia`, `btnConsultaAsistencia`, `btnReportes`, `btnRegistroRostro`, `btnCerrarSesion`
- Cada boton abre su formulario correspondiente; cerrar sesion llama `Sesion.limpiarSesion()` y abre `FormLogin`.

## FormPrincipalEmpleado
- Botones: `btnRegistrarAsistencia`, `btnConsultarAsistencia`, `btnCerrarSesion`

## FormGestionEmpleados
- `tablaEmpleados`: JTable
- Botones: `btnAgregar`, `btnEditar`, `btnEliminar`, `btnActualizar`, `btnVolver`
- Metodo auxiliar: `cargarEmpleados()`

## FormAgregarEmpleado
- JTextField: `txtCedula`, `txtNombre`, `txtApellido`, `txtContrasena`, `txtDepartamento`, `txtTelefono`
- JComboBox: `cmbRol` con `empleado`, `administrador`
- JComboBox: `cmbTipoEmpleado` con `tiempo_completo`, `tiempo_parcial`
- Botones: `btnGuardar`, `btnCancelar`

## FormEditarEmpleado
- JTextField: `txtCedula`, `txtNombre`, `txtApellido`, `txtDepartamento`, `txtTelefono`
- JComboBox: `cmbTipoEmpleado`
- Botones: `btnGuardar`, `btnCancelar`

## FormRegistroAsistencia
- `txtCedula`: JTextField
- `lblHoraActual`: JLabel
- Botones: `btnRegistrarEntrada`, `btnRegistrarSalida`, `btnVolver`
- Crear `RelojThread` en constructor y detenerlo al volver.

## FormConsultaAsistencia
- `txtCedula`: JTextField
- `txtFecha`: JTextField con formato `yyyy-mm-dd`
- `btnConsultar`: JButton
- `tablaConsulta`: JTable
- `btnVolver`: JButton

## FormReportes
- `txtCedula`: JTextField
- `cmbTipoReporte`: JComboBox con `tiempo_completo`, `tiempo_parcial`
- `cmbMes`: JComboBox con numeros 1 a 12
- `txtAnio`: JTextField
- Botones: `btnGenerar`, `btnVolver`

## FormRegistroRostro
- `txtCedula`: JTextField
- `btnBuscarEmpleado`: JButton
- `lblNombreEmpleado`: JLabel
- `lblCamara`: JLabel
- Botones: `btnIniciarCamara`, `btnCapturarMuestras`, `btnEntrenarModelo`, `btnDetenerCamara`, `btnVolver`
- `lblEstado`: JLabel

Puedes copiar los metodos auxiliares desde las clases `.java` ya incluidas y pegar solo el codigo de eventos en los botones del GUI Builder.
