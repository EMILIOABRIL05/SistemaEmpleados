package modelo;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

public class Asistencia {
    private int asiId;
    private int estId;
    private Date asiFecha;
    private Time asiHoraEntrada;
    private Time asiHoraSalida;
    private String asiJornada;
    private int asiMinutosAtraso;
    private int asiMinutosSalidaAnticipada;
    private BigDecimal asiDescuentoTotal;
    private BigDecimal asiHorasTrabajadas;

    public Asistencia() {
    }

    public Asistencia(int asiId, int estId, Date asiFecha, Time asiHoraEntrada, Time asiHoraSalida,
            String asiJornada, int asiMinutosAtraso, int asiMinutosSalidaAnticipada,
            BigDecimal asiDescuentoTotal, BigDecimal asiHorasTrabajadas) {
        this.asiId = asiId;
        this.estId = estId;
        this.asiFecha = asiFecha;
        this.asiHoraEntrada = asiHoraEntrada;
        this.asiHoraSalida = asiHoraSalida;
        this.asiJornada = asiJornada;
        this.asiMinutosAtraso = asiMinutosAtraso;
        this.asiMinutosSalidaAnticipada = asiMinutosSalidaAnticipada;
        this.asiDescuentoTotal = asiDescuentoTotal;
        this.asiHorasTrabajadas = asiHorasTrabajadas;
    }

    public int getAsiId() { return asiId; }
    public void setAsiId(int asiId) { this.asiId = asiId; }
    public int getEstId() { return estId; }
    public void setEstId(int estId) { this.estId = estId; }
    public Date getAsiFecha() { return asiFecha; }
    public void setAsiFecha(Date asiFecha) { this.asiFecha = asiFecha; }
    public Time getAsiHoraEntrada() { return asiHoraEntrada; }
    public void setAsiHoraEntrada(Time asiHoraEntrada) { this.asiHoraEntrada = asiHoraEntrada; }
    public Time getAsiHoraSalida() { return asiHoraSalida; }
    public void setAsiHoraSalida(Time asiHoraSalida) { this.asiHoraSalida = asiHoraSalida; }
    public String getAsiJornada() { return asiJornada; }
    public void setAsiJornada(String asiJornada) { this.asiJornada = asiJornada; }
    public int getAsiMinutosAtraso() { return asiMinutosAtraso; }
    public void setAsiMinutosAtraso(int asiMinutosAtraso) { this.asiMinutosAtraso = asiMinutosAtraso; }
    public int getAsiMinutosSalidaAnticipada() { return asiMinutosSalidaAnticipada; }
    public void setAsiMinutosSalidaAnticipada(int asiMinutosSalidaAnticipada) { this.asiMinutosSalidaAnticipada = asiMinutosSalidaAnticipada; }
    public BigDecimal getAsiDescuentoTotal() { return asiDescuentoTotal; }
    public void setAsiDescuentoTotal(BigDecimal asiDescuentoTotal) { this.asiDescuentoTotal = asiDescuentoTotal; }
    public BigDecimal getAsiHorasTrabajadas() { return asiHorasTrabajadas; }
    public void setAsiHorasTrabajadas(BigDecimal asiHorasTrabajadas) { this.asiHorasTrabajadas = asiHorasTrabajadas; }
}
