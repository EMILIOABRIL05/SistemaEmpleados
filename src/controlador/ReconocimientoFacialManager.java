package controlador;

import dao.EmpleadoDAO;
import dao.RostroDAO;
import dao.UsuarioDAO;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import modelo.Empleado;
import modelo.RostroEmpleado;
import modelo.Usuario;
import org.opencv.core.Mat;
import org.opencv.core.MatOfInt;
import org.opencv.core.MatOfRect;
import org.opencv.core.Rect;
import org.opencv.core.Size;
import org.opencv.face.LBPHFaceRecognizer;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;
import org.opencv.objdetect.CascadeClassifier;
import org.opencv.videoio.VideoCapture;
import util.OpenCVUtil;

public class ReconocimientoFacialManager {
    public static final double UMBRAL_CONFIANZA = 70.0;
    public static final String RUTA_CLASIFICADOR = "recursos/clasificadores/haarcascade_frontalface_alt.xml";
    public static final String RUTA_ROSTROS = "recursos/rostros";
    public static final String RUTA_MODELO = "recursos/modelos/modelo_lbph.xml";

    private VideoCapture camara;
    private CascadeClassifier detector;
    private Empleado empleadoReconocido;
    private double ultimaConfianza = 999.0;
    private final EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private final RostroDAO rostroDAO = new RostroDAO();

    public boolean inicializarOpenCV() {
        if (!OpenCVUtil.cargarOpenCV()) {
            JOptionPane.showMessageDialog(null, "Modulo de reconocimiento facial no configurado.");
            return false;
        }
        detector = new CascadeClassifier(RUTA_CLASIFICADOR);
        if (detector.empty()) {
            JOptionPane.showMessageDialog(null, "No se encontro el clasificador Haar: " + RUTA_CLASIFICADOR);
            return false;
        }
        return true;
    }

    public boolean verificarDependencias() {
        return inicializarOpenCV();
    }

    public boolean iniciarCamara() {
        if (!inicializarOpenCV()) return false;
        camara = new VideoCapture(0);
        return camara.isOpened();
    }

    public void detenerCamara() {
        if (camara != null && camara.isOpened()) camara.release();
    }

    public Mat detectarRostro(Mat frame) {
        Mat gris = new Mat();
        Imgproc.cvtColor(frame, gris, Imgproc.COLOR_BGR2GRAY);
        MatOfRect rostros = new MatOfRect();
        detector.detectMultiScale(gris, rostros);
        Rect[] encontrados = rostros.toArray();
        if (encontrados.length == 0) return null;
        return new Mat(gris, encontrados[0]);
    }

    public Mat preprocesarRostro(Mat rostro) {
        Mat procesado = new Mat();
        Imgproc.resize(rostro, procesado, new Size(160, 160));
        Imgproc.equalizeHist(procesado, procesado);
        return procesado;
    }

    public int capturarMuestras(String cedula, JLabel lblCamara, int cantidad) {
        Empleado empleado = empleadoDAO.buscarPorCedula(cedula);
        if (empleado == null) {
            JOptionPane.showMessageDialog(null, "Empleado no encontrado.");
            return 0;
        }
        if (camara == null || !camara.isOpened()) {
            JOptionPane.showMessageDialog(null, "Primero inicie la camara.");
            return 0;
        }
        int capturadas = 0;
        Mat frame = new Mat();
        while (capturadas < cantidad) {
            if (!camara.read(frame) || frame.empty()) continue;
            OpenCVUtil.mostrarMatEnLabel(frame, lblCamara);
            Mat rostro = detectarRostro(frame);
            if (rostro != null) {
                Mat procesado = preprocesarRostro(rostro);
                capturadas++;
                guardarImagenRostro(cedula, procesado, capturadas);
                try {
                    Thread.sleep(180);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        rostroDAO.registrarRostro(empleado.getEstId(), RUTA_ROSTROS + "/" + cedula, RUTA_MODELO, capturadas);
        return capturadas;
    }

    public boolean guardarImagenRostro(String cedula, Mat rostro, int numero) {
        File carpeta = new File(RUTA_ROSTROS, cedula);
        if (!carpeta.exists()) carpeta.mkdirs();
        File archivo = new File(carpeta, "rostro_" + numero + ".png");
        return Imgcodecs.imwrite(archivo.getPath(), rostro);
    }

    public boolean entrenarModelo() {
        if (!inicializarOpenCV()) return false;
        List<Mat> imagenes = new ArrayList<>();
        List<Integer> etiquetas = new ArrayList<>();
        for (RostroEmpleado registro : rostroDAO.obtenerRostrosActivos()) {
            File carpeta = new File(registro.getRosRutaCarpeta());
            File[] archivos = carpeta.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));
            if (archivos == null) continue;
            for (File archivo : archivos) {
                Mat img = Imgcodecs.imread(archivo.getPath(), Imgcodecs.IMREAD_GRAYSCALE);
                if (!img.empty()) {
                    imagenes.add(preprocesarRostro(img));
                    etiquetas.add(registro.getEstId());
                }
            }
        }
        if (imagenes.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay muestras para entrenar.");
            return false;
        }
        int[] labels = new int[etiquetas.size()];
        for (int i = 0; i < etiquetas.size(); i++) labels[i] = etiquetas.get(i);
        LBPHFaceRecognizer reconocedor = LBPHFaceRecognizer.create();
        reconocedor.train(imagenes, new MatOfInt(labels));
        new File("recursos/modelos").mkdirs();
        reconocedor.save(RUTA_MODELO);
        return true;
    }

    public LBPHFaceRecognizer cargarModelo() {
        if (!existeModeloEntrenado()) return null;
        LBPHFaceRecognizer reconocedor = LBPHFaceRecognizer.create();
        reconocedor.read(RUTA_MODELO);
        return reconocedor;
    }

    public boolean existeModeloEntrenado() {
        return new File(RUTA_MODELO).exists();
    }

    public Empleado reconocerRostroDesdeCamara() {
        empleadoReconocido = null;
        ultimaConfianza = 999.0;
        if (!inicializarOpenCV()) return null;
        if (!existeModeloEntrenado()) {
            JOptionPane.showMessageDialog(null, "Primero registre rostros y entrene el modelo.");
            return null;
        }
        if (!iniciarCamara()) {
            JOptionPane.showMessageDialog(null, "No se pudo abrir la camara.");
            return null;
        }
        LBPHFaceRecognizer reconocedor = cargarModelo();
        Mat frame = new Mat();
        long inicio = System.currentTimeMillis();
        try {
            while (System.currentTimeMillis() - inicio < 7000) {
                if (!camara.read(frame) || frame.empty()) continue;
                Mat rostro = detectarRostro(frame);
                if (rostro == null) continue;
                Mat procesado = preprocesarRostro(rostro);
                int[] etiqueta = new int[1];
                double[] confianza = new double[1];
                reconocedor.predict(procesado, etiqueta, confianza);
                ultimaConfianza = confianza[0];
                if (validarConfianza(ultimaConfianza)) {
                    empleadoReconocido = empleadoDAO.buscarPorId(etiqueta[0]);
                    return empleadoReconocido;
                }
            }
        } finally {
            detenerCamara();
        }
        return null;
    }

    public Usuario autenticarPorRostro() {
        Empleado empleado = reconocerRostroDesdeCamara();
        if (empleado == null) return null;
        Usuario usuario = usuarioDAO.buscarUsuarioPorEmpleadoId(empleado.getEstId());
        if (usuario != null && usuario.isUsuActivo()) {
            Sesion.guardarUsuario(usuario);
            return usuario;
        }
        return null;
    }

    public Empleado obtenerEmpleadoReconocido() {
        return empleadoReconocido;
    }

    public double getUltimaConfianza() {
        return ultimaConfianza;
    }

    public boolean validarConfianza(double confianza) {
        return confianza <= UMBRAL_CONFIANZA;
    }
}
