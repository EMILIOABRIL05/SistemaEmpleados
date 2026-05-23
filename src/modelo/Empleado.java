package modelo;

import java.math.BigDecimal;
import java.sql.Date;

public class Empleado {
    private int estId;
    private int usuId;
    private String estCedula;
    private String estNombre;
    private String estApellido;
    private String estTelefono;
    private String estDepartamento;
    private String estTipo;
    private BigDecimal estSueldoBase;
    private BigDecimal estTarifaHora;
    private Date estFechaIngreso;
    private boolean estActivo;

    public Empleado() {
    }

    public Empleado(int estId, int usuId, String estCedula, String estNombre, String estApellido,
            String estTelefono, String estDepartamento, String estTipo, BigDecimal estSueldoBase,
            BigDecimal estTarifaHora, Date estFechaIngreso, boolean estActivo) {
        this.estId = estId;
        this.usuId = usuId;
        this.estCedula = estCedula;
        this.estNombre = estNombre;
        this.estApellido = estApellido;
        this.estTelefono = estTelefono;
        this.estDepartamento = estDepartamento;
        this.estTipo = estTipo;
        this.estSueldoBase = estSueldoBase;
        this.estTarifaHora = estTarifaHora;
        this.estFechaIngreso = estFechaIngreso;
        this.estActivo = estActivo;
    }

    public int getEstId() { return estId; }
    public void setEstId(int estId) { this.estId = estId; }
    public int getUsuId() { return usuId; }
    public void setUsuId(int usuId) { this.usuId = usuId; }
    public String getEstCedula() { return estCedula; }
    public void setEstCedula(String estCedula) { this.estCedula = estCedula; }
    public String getEstNombre() { return estNombre; }
    public void setEstNombre(String estNombre) { this.estNombre = estNombre; }
    public String getEstApellido() { return estApellido; }
    public void setEstApellido(String estApellido) { this.estApellido = estApellido; }
    public String getEstTelefono() { return estTelefono; }
    public void setEstTelefono(String estTelefono) { this.estTelefono = estTelefono; }
    public String getEstDepartamento() { return estDepartamento; }
    public void setEstDepartamento(String estDepartamento) { this.estDepartamento = estDepartamento; }
    public String getEstTipo() { return estTipo; }
    public void setEstTipo(String estTipo) { this.estTipo = estTipo; }
    public BigDecimal getEstSueldoBase() { return estSueldoBase; }
    public void setEstSueldoBase(BigDecimal estSueldoBase) { this.estSueldoBase = estSueldoBase; }
    public BigDecimal getEstTarifaHora() { return estTarifaHora; }
    public void setEstTarifaHora(BigDecimal estTarifaHora) { this.estTarifaHora = estTarifaHora; }
    public Date getEstFechaIngreso() { return estFechaIngreso; }
    public void setEstFechaIngreso(Date estFechaIngreso) { this.estFechaIngreso = estFechaIngreso; }
    public boolean isEstActivo() { return estActivo; }
    public void setEstActivo(boolean estActivo) { this.estActivo = estActivo; }
    public String getNombreCompleto() { return estNombre + " " + estApellido; }

    @Override
    public String toString() {
        return estCedula + " - " + getNombreCompleto();
    }
}
