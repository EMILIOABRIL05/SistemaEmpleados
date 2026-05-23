package util;

import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;

public class RelojThread extends Thread {
    private final JLabel etiqueta;
    private volatile boolean activo = true;
    private final SimpleDateFormat formato = new SimpleDateFormat("HH:mm:ss");

    public RelojThread(JLabel etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public void run() {
        while (activo) {
            etiqueta.setText(formato.format(new Date()));
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                activo = false;
                Thread.currentThread().interrupt();
            }
        }
    }

    public void detener() {
        activo = false;
    }
}
