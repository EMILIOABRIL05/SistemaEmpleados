# SistemaEmpleados - Entrega

## 1. Importar base en phpMyAdmin
1. Abrir `http://localhost/phpmyadmin`.
2. Ir a **Importar**.
3. Seleccionar `script_bd.sql`.
4. Ejecutar. El script crea `sistema_empleados`, tablas, indices, llaves foraneas y datos de prueba.

Usuarios de prueba:
- Admin: cedula `1800000000`, contrasena `admin123`.
- Empleados: cedulas `1800000001` a `1800000010`, contrasena `emp123`.

## 2. Librerias para NetBeans Ant
Agregar en **Project Properties -> Libraries -> Add JAR/Folder**:
- MySQL Connector/J: `mysql-connector-j-8.x.x.jar`.
- JasperReports y dependencias: `jasperreports-x.x.x.jar`, `commons-beanutils`, `commons-collections`, `commons-digester`, `commons-logging`, `itext` o `openpdf`, `groovy`, `jfreechart` si tu version lo pide.
- OpenCV Java: `opencv-4xx.jar`.
- OpenCV nativo: `opencv_java4xx.dll`, por ejemplo en `C:\opencv\build\java\x64`.
- Para LBPH: OpenCV debe estar compilado con `opencv_contrib` y exponer `org.opencv.face.LBPHFaceRecognizer`, o usar JavaCV presets de OpenCV con contrib.

Configurar DLL:
- Opcion 1: copiar `opencv_java4xx.dll` a una carpeta incluida en `PATH`.
- Opcion 2: en NetBeans, **Run -> VM Options**: `-Djava.library.path=C:\opencv\build\java\x64`.
- La carga se hace con `System.loadLibrary(Core.NATIVE_LIBRARY_NAME);`.

Archivos faciales:
- Clasificador: `recursos/clasificadores/haarcascade_frontalface_alt.xml`.
- Muestras: `recursos/rostros/CEDULA/rostro_1.png`.
- Modelo: `recursos/modelos/modelo_lbph.xml`.

## 3. Reportes Jasper
Los `.jrxml` base estan en `reportes/`.

Parametros:
- `cedula`: `java.lang.String`
- `mes`: `java.lang.Integer`
- `anio`: `java.lang.Integer`

Campos tiempo completo:
- `empleado`, `cedula`, `fecha`, `hora_entrada`, `hora_salida`, `minutos_atraso`, `minutos_salida_anticipada`, `descuento_total`, `sueldo_base`, `sueldo_neto`

Campos tiempo parcial:
- `empleado`, `cedula`, `fecha`, `hora_entrada`, `hora_salida`, `horas_trabajadas`, `tarifa_hora`, `total_a_pagar`

Si prefieres el wizard:
1. New File -> Report Wizard / JasperReport.
2. Crear `ReporteTiempoCompleto.jrxml` y `ReporteTiempoParcial.jrxml`.
3. Usar las consultas dentro de cada `.jrxml`.
4. Probar con cedula `1800000001`, mes `5`, anio `2026` para tiempo completo.
5. Probar con cedula `1800000006`, mes `5`, anio `2026` para tiempo parcial.

## 4. Reconocimiento facial
Arquitectura:
1. Deteccion: Haar Cascade localiza rostro en camara.
2. Registro: captura 20 a 30 muestras por empleado.
3. Entrenamiento: LBPH entrena con carpetas `recursos/rostros/CEDULA`.
4. Reconocimiento: predice `estId` y confianza.
5. Autenticacion: acepta solo si `confianza <= 70.0`, busca usuario activo y abre menu segun rol.

Importante:
- Deteccion facial no es autenticacion.
- LBPH usa menor confianza como mejor coincidencia.
- Si OpenCV no esta configurado, el login normal sigue funcionando.
- Landmarks/Face Mesh quedan como mejora futura porque requieren modelos adicionales y complican la instalacion Ant.

## 5. Pruebas manuales
- Login admin: `1800000000/admin123`.
- Login empleado: `1800000001/emp123`.
- Crear empleado desde Gestion empleados.
- Editar empleado seleccionado.
- Desactivar empleado seleccionado.
- Registrar entrada normal antes o a las 08:00.
- Registrar entrada con atraso despues de las 08:00.
- Registrar salida normal a las 17:00.
- Registrar salida anticipada antes de la salida esperada.
- Consultar asistencia con fecha `2026-05-18`.
- Generar reporte tiempo completo con `1800000001`, mes `5`, anio `2026`.
- Generar reporte tiempo parcial con `1800000006`, mes `5`, anio `2026`.
- Registrar rostro: buscar cedula, iniciar camara, capturar 25 muestras.
- Entrenar modelo facial.
- Login facial exitoso con empleado registrado.
- Login facial fallido con rostro no registrado.
- OpenCV no configurado: debe mostrar “Modulo de reconocimiento facial no configurado”.
- Modelo no entrenado: debe mostrar “Primero registre rostros y entrene el modelo”.

## 6. Division por integrantes
- Persona 1: `script_bd.sql`, `ConexionDB.java`, `UsuarioDAO.java`, `EmpleadoDAO.java`.
- Persona 2: `FormLogin.java`, `FormPrincipalAdmin.java`, `FormPrincipalEmpleado.java`, `Sesion.java`.
- Persona 3: `FormGestionEmpleados.java`, `FormAgregarEmpleado.java`, `FormEditarEmpleado.java`.
- Persona 4: `FormRegistroAsistencia.java`, `AsistenciaDAO.java`, `CalculadoraDescuentos.java`, `RelojThread.java`.
- Persona 5: `FormReportes.java`, `ReporteManager.java`, reportes `.jrxml`.
- Persona 6: `FormConsultaAsistencia.java`, `FormRegistroRostro.java`, integracion, pruebas y reconocimiento facial.
