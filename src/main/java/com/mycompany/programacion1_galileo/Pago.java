//Parte de Sukedi
package com.mycompany.programacion1_galileo;
public class Pago {
    private int codigoPago;
    private double pagoTotal;
    private String fechaPago;
    private double monto;
    private String metodoPago;
    private String estado;
    private Estudiante alumno;
    private Evaluacion evaluacion;
    
    public Pago(int codigoPago, double pagoTotal, String fechaPago, double monto, String metodoPago, Estudiante alumno) {
        setCodigoPago(codigoPago);
        setMonto(monto);
        setPagoTotal(pagoTotal);
        setFechaPago(fechaPago);
        setMetodoPago(metodoPago);
        this.estado = "Pendiente";
        this.alumno = alumno;
    }

    public void setCodigoPago(int codigoPago) {
        this.codigoPago = codigoPago;
    }

    public void setPagoTotal(double pagoTotal) {
        if(pagoTotal < 0){
            throw new IllegalArgumentException("Error. Monto inválido");
        } else {
            this.pagoTotal = pagoTotal;
        }
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    public void setMonto(double monto) {
        if(monto < 0){
            throw new IllegalArgumentException("Error. Monto inválido");
        }
        this.monto = monto;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public int getCodigoPago() {
        return codigoPago;
    }

    public double getPagoTotal() {
        return pagoTotal;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public double getMonto() {
        return monto;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public Estudiante getAlumno() {
        return alumno;
    }
    
    public Evaluacion getEvaluacion() {
        return evaluacion;
    }
    
    public boolean estaPagado() {
        return "Pagado".equals(estado);
    }
    
    public void registrarPago() {
        System.out.println("Pago registrado correctamente.");
    }
    
    public double calcularSaldoPendiente() {
        return pagoTotal - monto;
    }
    
    public void generarComprobante() {
        
        System.out.println("--- COMPROBANTE DE PAGO ---");
        System.out.println("Codigo: " + codigoPago);
        System.out.println("Fecha: " + fechaPago);
        System.out.println("Monto: S/ " + monto);
        System.out.println("Método: " + metodoPago);
        System.out.println("Estado: " + estado);
        System.out.println("Alumno: " + alumno.getNombreCompleto());
    }
    
    public void confirmarPago() {
        if (calcularSaldoPendiente() > 0) {
            throw new IllegalStateException("Error. Aun hay un saldo pendiente de S/ " + calcularSaldoPendiente());
        }
        estado = "Pagado";
        System.out.println("Pago confirmado.");
    }
    
    public Evaluacion crearEvaluacion(String nombreEvaluacion, String tipoEvaluacion,
                                      String fechaEvaluacion, int numeroPreguntas) {
        if (!estaPagado()) {
            throw new IllegalStateException("Error. No se puede dar una evaluacion sin haber pagado.");
        }
        if (evaluacion != null) {
            throw new IllegalStateException("Error. Este pago ya tiene una evaluacion asociada.");
        }
        evaluacion = new Evaluacion(this, nombreEvaluacion, tipoEvaluacion, fechaEvaluacion, numeroPreguntas);
        return evaluacion;
    }
}