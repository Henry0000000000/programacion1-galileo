package com.mycompany.programacion1_galileo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Evaluacion {
    private String cod_evaluacion;
    private String tipoEvaluacion;
    private LocalDate fechaEvaluacion;
    private double notaMax;
    private int numeroPreguntas;
    private int duracionEvaluacion;
    private List<Detalle_Evaluacion> detalles = new ArrayList<>();

    
    public Evaluacion(String cod_evaluacion, String tipoEvaluacion, LocalDate fechaEvaluacion, int numeroPreguntas, int duracionEvaluacion) {
       
        setCodEvaluacion (cod_evaluacion);
        setTipoEvaluacion(tipoEvaluacion);
        setFechaEvaluacion(fechaEvaluacion);
        setNumeroPreguntas(numeroPreguntas);
        setDuracionEvaluacion(duracionEvaluacion);
    }

    private void setCodEvaluacion (String cod_evaluacion) {
        
        if (cod_evaluacion.isEmpty()) {
            throw new IllegalArgumentException ("Error, toda evaluación debe tener un codigo");
        }
        
        this.cod_evaluacion = cod_evaluacion;
    }
    

    private void setTipoEvaluacion(String tipoEvaluacion) {
        this.tipoEvaluacion = tipoEvaluacion;
    }

    private void setFechaEvaluacion(LocalDate fechaEvaluacion) {
        if (fechaEvaluacion.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Error, no puedes poner una fecha pasada");
            
        }
        this.fechaEvaluacion = fechaEvaluacion;
    }
    
 
    private void setNumeroPreguntas(int numeroPreguntas) {
        if(numeroPreguntas < 0) {
            throw new IllegalArgumentException("Error. La evaluacion no cuenta con preguntas");
        } else {
            this.notaMax = numeroPreguntas*4;
            this.numeroPreguntas = numeroPreguntas;
        }
    }

    public void setDuracionEvaluacion(int duracionEvaluacion) {
        if(duracionEvaluacion < 0) {
            throw new IllegalArgumentException("Error. Debe determinar cuanto tiempo va a durar el examen");
        } else {
            this.duracionEvaluacion = duracionEvaluacion;
        }
    }

    public String getCodigoEvaluacion() {
        return cod_evaluacion;
    }
    
    public String getTipoEvaluacion() {
        return tipoEvaluacion;
    }


    public LocalDate getFechaEvaluacion() {
        return fechaEvaluacion;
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
    
    public void agregarDetalle(Detalle_Evaluacion detalle) {
        
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle no puede ser nulo");
        }
        
        if (detalle.getEvaluacion() != this) {
            throw new IllegalArgumentException ("El detalle pertenece a otra evaluacion");
        }
        
        detalles.add(detalle);
    }
   
    public void mostrarEvaluacion() {
        System.out.println("Codigo de Evaluacion: " + cod_evaluacion);
        System.out.println("Tipo: " + tipoEvaluacion);
        System.out.println("Fecha: " + fechaEvaluacion);
        System.out.println("Nota máxima: " + notaMax);
        System.out.println("Numero de preguntas: " + numeroPreguntas);
        System.out.println("Duracion: " + duracionEvaluacion + " horas");
        System.out.println("");
        System.out.println("DETALLES DE LA EVALUACION");
        
        if(detalles.isEmpty()) {
            System.out.println("No existen detalles registrados");
        } else {
            
            for (Detalle_Evaluacion de : detalles) {
                de.mostrar();
            }
        }
        
        
    }
    
}