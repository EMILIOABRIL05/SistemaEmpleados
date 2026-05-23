package controlador;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalTime;

public class CalculadoraDescuentos {
    public static final LocalTime HORA_ENTRADA = LocalTime.of(8, 0);
    public static final LocalTime SALIDA_COMPLETA = LocalTime.of(17, 0);
    public static final LocalTime SALIDA_MANANA = LocalTime.of(13, 0);
    public static final BigDecimal VALOR_MINUTO = new BigDecimal("0.20");

    public int calcularMinutosAtraso(LocalTime entrada) {
        if (entrada == null || !entrada.isAfter(HORA_ENTRADA)) return 0;
        return (int) Duration.between(HORA_ENTRADA, entrada).toMinutes();
    }

    public int calcularMinutosSalidaAnticipada(LocalTime salida, String tipoEmpleado, LocalTime entrada) {
        if (salida == null) return 0;
        LocalTime esperada = SALIDA_COMPLETA;
        if ("tiempo_parcial".equals(tipoEmpleado) && entrada != null && entrada.isBefore(LocalTime.of(12, 0))) {
            esperada = SALIDA_MANANA;
        }
        return salida.isBefore(esperada) ? (int) Duration.between(salida, esperada).toMinutes() : 0;
    }

    public BigDecimal calcularDescuento(int minutos) {
        return VALOR_MINUTO.multiply(BigDecimal.valueOf(minutos)).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularHorasTrabajadas(LocalTime entrada, LocalTime salida) {
        if (entrada == null || salida == null || !salida.isAfter(entrada)) return BigDecimal.ZERO;
        long minutos = Duration.between(entrada, salida).toMinutes();
        if (entrada.isBefore(LocalTime.of(13, 0)) && salida.isAfter(LocalTime.of(14, 0))) {
            minutos -= 60;
        }
        minutos = Math.min(minutos, 480);
        return BigDecimal.valueOf(minutos).divide(BigDecimal.valueOf(60), 2, RoundingMode.HALF_UP);
    }
}
