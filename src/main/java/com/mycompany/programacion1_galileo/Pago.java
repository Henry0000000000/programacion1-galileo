//Parte de Sukedi
package com.mycompany.programacion1_galileo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pago {
    private int codigoPago;
    private String tipoPago;
    private double pagoTotal;
    private boolean esEnCuotas;
    private int totalCuotas;
    private String estado;
    private Matricula matricula;
    private Contrato contrato;
    private List<DetallePago> detalles = new ArrayList<>();

    public Pago(int codigoPago, Matricula matricula, LocalDate fechaPago, String metodoPago) {
        if (matricula == null) {
            throw new IllegalArgumentException("Error. La matricula no puede ser nula.");
        }
        setCodigoPago(codigoPago);
        this.tipoPago = "MATRICULA";
        this.matricula = matricula;
        this.contrato = null;
        this.pagoTotal = matricula.getPagoTotal();
        this.esEnCuotas = false;
        this.totalCuotas = 1;
        this.detalles.add(new DetallePago(1, this.pagoTotal, fechaPago, metodoPago));
        this.estado = "Pagado";
        matricula.agregarPago(this);
    }

    public Pago(int codigoPago, Matricula matricula, String metodoPago) {
        this(codigoPago, matricula, LocalDate.now(), metodoPago);
    }

    public Pago(int codigoPago, Matricula matricula, int totalCuotas) {
        if (matricula == null) {
            throw new IllegalArgumentException("Error. La matricula no puede ser nula.");
        }
        if (totalCuotas < 2) {
            throw new IllegalArgumentException("Error. Para pago en cuotas debe indicar al menos 2 cuotas.");
        }
        setCodigoPago(codigoPago);
        this.tipoPago = "MATRICULA";
        this.matricula = matricula;
        this.contrato = null;
        this.pagoTotal = matricula.getPagoTotal();
        this.esEnCuotas = true;
        this.totalCuotas = totalCuotas;
        this.estado = "Pendiente";
        matricula.agregarPago(this);
    }

    public Pago(int codigoPago, Contrato contrato, LocalDate fechaPago, String metodoPago) {
        if (contrato == null) {
            throw new IllegalArgumentException("Error. El contrato no puede ser nulo.");
        }
        double montoPorHoras = contrato.calcularMontoAPagar();
        if (montoPorHoras <= 0) {
            throw new IllegalStateException(
                    "Error. El docente no tiene horas cumplidas registradas para generar el pago.");
        }
        setCodigoPago(codigoPago);
        this.tipoPago = "CONTRATO";
        this.contrato = contrato;
        this.matricula = null;
        this.pagoTotal = montoPorHoras;
        this.esEnCuotas = false;
        this.totalCuotas = 1;
        this.detalles.add(new DetallePago(1, this.pagoTotal, fechaPago, metodoPago));
        this.estado = "Pagado";
        contrato.agregarPago(this);
    }

    public Pago(int codigoPago, Contrato contrato, String metodoPago) {
        this(codigoPago, contrato, LocalDate.now(), metodoPago);
    }

    public Pago(int codigoPago, Contrato contrato, int totalCuotas) {
        if (contrato == null) {
            throw new IllegalArgumentException("Error. El contrato no puede ser nulo.");
        }
        if (totalCuotas < 2) {
            throw new IllegalArgumentException("Error. Para pago en cuotas debe indicar al menos 2 cuotas.");
        }
        double montoPorHoras = contrato.calcularMontoAPagar();
        if (montoPorHoras <= 0) {
            throw new IllegalStateException(
                    "Error. El docente no tiene horas cumplidas registradas para generar el pago.");
        }
        setCodigoPago(codigoPago);
        this.tipoPago = "CONTRATO";
        this.contrato = contrato;
        this.matricula = null;
        this.pagoTotal = montoPorHoras;
        this.esEnCuotas = true;
        this.totalCuotas = totalCuotas;
        this.estado = "Pendiente";
        contrato.agregarPago(this);
    }

    public void setCodigoPago(int codigoPago) {
        if (codigoPago <= 0) {
            throw new IllegalArgumentException("Error. Codigo de pago invalido.");
        }
        this.codigoPago = codigoPago;
    }

    public void registrarCuota(double montoAbonado, LocalDate fechaPago, String metodoPago) {
        if (estaPagado()) {
            throw new IllegalStateException("Error. Este pago ya se encuentra cancelado.");
        }
        if (detalles.size() >= totalCuotas) {
            throw new IllegalStateException("Error. Ya se registro el numero maximo de cuotas.");
        }
        double saldo = calcularSaldoPendiente();
        if (montoAbonado > saldo + 0.001) {
            throw new IllegalArgumentException("Error. El monto excede el saldo pendiente de S/ " + saldo);
        }
        if (detalles.size() == totalCuotas - 1 && montoAbonado < saldo - 0.001) {
            throw new IllegalArgumentException(
                    "Error. En la ultima cuota debe cancelar el saldo pendiente exacto de S/ " + saldo);
        }
        int numeroCuota = detalles.size() + 1;
        detalles.add(new DetallePago(numeroCuota, montoAbonado, fechaPago, metodoPago));
        if (calcularSaldoPendiente() <= 0.001) {
            this.estado = "Pagado";
        }
    }

    public void registrarCuota(double montoAbonado, String metodoPago) {
        registrarCuota(montoAbonado, LocalDate.now(), metodoPago);
    }

    public int getCodigoPago() {
        return codigoPago;
    }

    public String getTipoPago() {
        return tipoPago;
    }

    public double getPagoTotal() {
        return pagoTotal;
    }

    public boolean isEsEnCuotas() {
        return esEnCuotas;
    }

    public int getTotalCuotas() {
        return totalCuotas;
    }

    public double getMontoAbonadoTotal() {
        double suma = 0;
        for (DetallePago d : detalles) {
            suma += d.getMontoAbonado();
        }
        return suma;
    }

    public double getMonto() {
        return getMontoAbonadoTotal();
    }

    public LocalDate getFechaPago() {
        if (detalles.isEmpty()) {
            return null;
        }
        return detalles.get(detalles.size() - 1).getFechaPago();
    }

    public String getMetodoPago() {
        if (detalles.isEmpty()) {
            return "Sin abonos";
        }
        return detalles.get(detalles.size() - 1).getMetodoPago();
    }

    public String getEstado() {
        return estado;
    }

    public Matricula getMatricula() {
        return matricula;
    }

    public Contrato getContrato() {
        return contrato;
    }

    public Estudiante getAlumno() {
        if (matricula != null) {
            return matricula.getEstudiante();
        } else {
            return null;
        }
    }

    public Docente getDocente() {
        if (contrato != null) {
            return contrato.getDocente();
        } else {
            return null;
        }
    }

    public List<DetallePago> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    public boolean estaPagado() {
        return "Pagado".equals(estado);
    }

    public void registrarPago() {
        System.out.println("Pago registrado correctamente.");
    }

    public double calcularSaldoPendiente() {
        return Math.max(0.0, pagoTotal - getMontoAbonadoTotal());
    }

    public void confirmarPago() {
        if (calcularSaldoPendiente() > 0.001) {
            throw new IllegalStateException("Error. Aun hay un saldo pendiente de S/ " + calcularSaldoPendiente());
        }
        estado = "Pagado";
        System.out.println("Pago confirmado.");
    }

    public void generarComprobante() {
        System.out.println("--- COMPROBANTE DE PAGO ---");
        System.out.println("Código: " + codigoPago);
        System.out.println("Tipo de pago: " + tipoPago);
        if (matricula != null) {
            System.out.println("Matrícula: " + matricula.getCodigoMatricula()
                    + " | Ciclo: " + matricula.getCiclo().getNombreCiclo());
            System.out.println("Estudiante: " + matricula.getNombreCompleto()
                    + " (DNI: " + matricula.getDni() + ")");
        } else if (contrato != null) {
            System.out.println("Contrato: " + contrato.getCodigoContrato()
                    + " | Horas cumplidas: " + contrato.getHorasCumplidas()
                    + "/" + contrato.getHorasTotales());
            System.out.println("Docente: " + contrato.getDocente().getNombreCompleto()
                    + " (DNI: " + contrato.getDocente().getDni() + ")");
        }
        String textoModalidad;
        if (esEnCuotas) {
            textoModalidad = "Cuotas (" + detalles.size() + "/" + totalCuotas + ")";
        } else {
            textoModalidad = "Cuota única";
        }
        
        System.out.println("Modalidad: " + textoModalidad);
        System.out.printf("Pago total: S/ %.2f" + pagoTotal + " | Abonado: S/ %.2f" + getMontoAbonadoTotal() + " | Saldo: S/ %.2f%n" + calcularSaldoPendiente());
        System.out.println("Estado: " + estado);
        for (DetallePago d : detalles) {
            System.out.println("  - " + d);
        }
    }
}