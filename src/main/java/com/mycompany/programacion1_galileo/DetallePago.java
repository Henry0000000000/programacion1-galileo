package com.mycompany.programacion1_galileo;
import java.time.LocalDate;

public class DetallePago {
    private int numeroCuota;
    private double montoAbonado;
    private LocalDate fechaPago;
    private String metodoPago;

    DetallePago(int numeroCuota, double montoAbonado, LocalDate fechaPago, String metodoPago) {
        if (numeroCuota <= 0) {
            throw new IllegalArgumentException("Error. El numero de cuota debe ser mayor a 0.");
        }
        if (montoAbonado <= 0) {
            throw new IllegalArgumentException("Error. El monto abonado debe ser mayor a 0.");
        }
        if (fechaPago == null) {
            throw new IllegalArgumentException("Error. Ingrese una fecha valida.");
        }
        if (metodoPago == null || metodoPago.trim().isEmpty()) {
            throw new IllegalArgumentException("Error. Ingrese un metodo de pago valido.");
        }
        this.numeroCuota = numeroCuota;
        this.montoAbonado = montoAbonado;
        this.fechaPago = fechaPago;
        this.metodoPago = metodoPago;
    }

    DetallePago(int numeroCuota, double montoAbonado, String metodoPago) {
        this(numeroCuota, montoAbonado, LocalDate.now(), metodoPago);
    }

    public int getNumeroCuota() {
        return numeroCuota;
    }

    public double getMontoAbonado() {
        return montoAbonado;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    @Override
    public String toString() {
        return String.format("Cuota #%d" + numeroCuota + " | Abonado: S/ %.2f" + montoAbonado + " | Fecha: %s" + fechaPago +"| Método: %s" + metodoPago);
    }
}