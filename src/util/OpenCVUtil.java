package util;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import org.opencv.core.Core;
import org.opencv.core.Mat;

public class OpenCVUtil {
    private static boolean cargado = false;

    public static boolean cargarOpenCV() {
        if (cargado) return true;
        try {
            System.loadLibrary(Core.NATIVE_LIBRARY_NAME);
            cargado = true;
            return true;
        } catch (UnsatisfiedLinkError ex) {
            return false;
        }
    }

    public static boolean existeClasificador() {
        return new File("recursos/clasificadores/haarcascade_frontalface_alt.xml").exists();
    }

    public static ImageIcon matAIcono(Mat mat) {
        BufferedImage imagen = matABufferedImage(mat);
        return new ImageIcon(imagen);
    }

    public static void mostrarMatEnLabel(Mat mat, JLabel label) {
        label.setIcon(matAIcono(mat));
    }

    public static BufferedImage matABufferedImage(Mat mat) {
        int tipo = BufferedImage.TYPE_BYTE_GRAY;
        if (mat.channels() > 1) tipo = BufferedImage.TYPE_3BYTE_BGR;
        int bufferSize = mat.channels() * mat.cols() * mat.rows();
        byte[] bytes = new byte[bufferSize];
        mat.get(0, 0, bytes);
        BufferedImage imagen = new BufferedImage(mat.cols(), mat.rows(), tipo);
        byte[] target = ((DataBufferByte) imagen.getRaster().getDataBuffer()).getData();
        System.arraycopy(bytes, 0, target, 0, bytes.length);
        return imagen;
    }
}
