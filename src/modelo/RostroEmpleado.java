package modelo;

import java.sql.Timestamp;

public class RostroEmpleado {
    private int rosId;
    private int estId;
    private String rosRutaCarpeta;
    private String rosRutaModelo;
    private int rosCantidadMuestras;
    private Timestamp rosFechaRegistro;
    private boolean rosActivo;

    public RostroEmpleado() {
    }

    public RostroEmpleado(int rosId, int estId, String rosRutaCarpeta, String rosRutaModelo,
            int rosCantidadMuestras, Timestamp rosFechaRegistro, boolean rosActivo) {
        this.rosId = rosId;
        this.estId = estId;
        this.rosRutaCarpeta = rosRutaCarpeta;
        this.rosRutaModelo = rosRutaModelo;
        this.rosCantidadMuestras = rosCantidadMuestras;
        this.rosFechaRegistro = rosFechaRegistro;
        this.rosActivo = rosActivo;
    }

    public int getRosId() { return rosId; }
    public void setRosId(int rosId) { this.rosId = rosId; }
    public int getEstId() { return estId; }
    public void setEstId(int estId) { this.estId = estId; }
    public String getRosRutaCarpeta() { return rosRutaCarpeta; }
    public void setRosRutaCarpeta(String rosRutaCarpeta) { this.rosRutaCarpeta = rosRutaCarpeta; }
    public String getRosRutaModelo() { return rosRutaModelo; }
    public void setRosRutaModelo(String rosRutaModelo) { this.rosRutaModelo = rosRutaModelo; }
    public int getRosCantidadMuestras() { return rosCantidadMuestras; }
    public void setRosCantidadMuestras(int rosCantidadMuestras) { this.rosCantidadMuestras = rosCantidadMuestras; }
    public Timestamp getRosFechaRegistro() { return rosFechaRegistro; }
    public void setRosFechaRegistro(Timestamp rosFechaRegistro) { this.rosFechaRegistro = rosFechaRegistro; }
    public boolean isRosActivo() { return rosActivo; }
    public void setRosActivo(boolean rosActivo) { this.rosActivo = rosActivo; }
}
