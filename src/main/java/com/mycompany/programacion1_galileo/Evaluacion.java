package com.mycompany.programacion1_galileo;
import java.time.LocalTime;
public class Evaluacion {
    private String nombreEvaluacion;
    private String tipoEvaluacion;
    private double calificacion;
    private String fechaEvaluacion;
    private LocalTime horaEvaluacion;
    private double notaMax;
    private int numeroPreguntas;
    private int duracionEvaluacion;
    private boolean calificada;
    private final static double LIMITE_BASICO_1 = 8;
    private final static double LIMITE_BASICO_2 = 12;
    private final static double LIMITE_INTERMEDIO = 16;
    private final Pago pago;
    private Ciclo ciclo;

    
    public Evaluacion(Pago pago, String nombreEvaluacion, String tipoEvaluacion, String fechaEvaluacion, int numeroPreguntas) {
        if (pago == null || !pago.estaPagado()) {
            throw new IllegalStateException("Error. No se puede dar una evaluacion sin haber pagado.");
        }
        this.pago = pago;
        setNombreEvaluacion(nombreEvaluacion);
        setTipoEvaluacion(tipoEvaluacion);
        setFechaEvaluacion(fechaEvaluacion);
        setNumeroPreguntas(numeroPreguntas);
    }

    private void setNombreEvaluacion(String nombreEvaluacion) {
        this.nombreEvaluacion = nombreEvaluacion;
    }

    private void setTipoEvaluacion(String tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    private void setFechaEvaluacion(String fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public void setCalificacion(double calificacion) {
        if(calificacion < 0 || calificacion > notaMax) {
            throw new IllegalArgumentException("Error. Nota máxima inválida");
        } else {
            this.calificacion = calificacion;
            this.calificada = true;
        }
    }
    
 
    private void setNumeroPreguntas(int numeroPreguntas) {
        if(numeroPreguntas < 0) {
            throw new IllegalArgumentException("Error. Nota máxima inválida");
        } else {
            this.notaMax = numeroPreguntas*4;
            this.numeroPreguntas = numeroPreguntas;
        }
    }

    public void setDuracionEvaluacion(int duracionEvaluacion) {
        if(duracionEvaluacion < 0) {
            throw new IllegalArgumentException("Error. Nota máxima inválida");
        } else {
            this.duracionEvaluacion = duracionEvaluacion;
        }
    }

    public String getNombreEvaluacion() {
        return nombreEvaluacion;
    }

    public String getTipoEvaluacion() {
        return tipoEvaluacion;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public String getFechaEvaluacion() {
        return fechaEvaluacion;
    }

    public LocalTime getHoraEvaluacion() {
        return horaEvaluacion;
    }

    public double getNotaMax() {
        return notaMax;
    }

    public int getNumeroPreguntas() {
        return numeroPreguntas;
    }

    public int getDuracionEvaluacion() {
        return duracionEvaluacion;
    }
    
    public Pago getPago() {
        return pago;
    }

    public Ciclo getCiclo() {
        return ciclo;
    }
    
    public void calcularPuntaje(double aciertos) {
        if(aciertos < 0 || aciertos*4 > notaMax){
            throw new IllegalArgumentException("Error. Los aciertos son negativos o superan la calificacion maxima");
        }
        setCalificacion(aciertos*4);
    }
    
    public double notaVigesimal(double calificacion) {
        return (calificacion*20)/notaMax;
    }
    
    public void determinarCiclo(String turno) {
        if (!calificada) {
            throw new IllegalStateException("Error. Primero se debe calificar la evaluacion.");
        }
        if (ciclo != null) {
            throw new IllegalStateException("Error. La evaluacion ya determino un ciclo.");
        }
        double nota = notaVigesimal(calificacion);
        String nombreCiclo;
        if (nota < LIMITE_BASICO_1) {
            nombreCiclo = "Básico 1";
        } else if (nota < LIMITE_BASICO_2) {
            nombreCiclo = "Básico 2";
        } else if (nota < LIMITE_INTERMEDIO) {
            nombreCiclo = "Intermedio";
        } else {
            nombreCiclo = "Avanzado";
        }
        ciclo = new Ciclo(nombreCiclo, turno);
    }
    
    public void mostrarEvaluacion() {
        System.out.println("Nombre: " + nombreEvaluacion);
        System.out.println("Tipo: " + tipoEvaluacion);
        System.out.println("Fecha: " + fechaEvaluacion);
        System.out.println("Nota máxima: " + notaMax);
        System.out.println("Numero de preguntas: " + numeroPreguntas);
        System.out.println("Alumno: " + pago.getAlumno().getNombreCompleto());
        System.out.println("Ciclo asignado: " + (ciclo != null ? ciclo.getNombreCiclo() : "Aun sin determinar"));
    }
}
