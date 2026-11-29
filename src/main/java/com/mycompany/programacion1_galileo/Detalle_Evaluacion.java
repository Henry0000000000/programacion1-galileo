package com.mycompany.programacion1_galileo;

import java.time.LocalTime;

/**
 *
 * @author HP
 */
public class Detalle_Evaluacion {
    
    private String nombreEvaluacion;
    private LocalTime horaEvaluacion;
    private int aciertos;
    private int malas;
    private int vacios;
    private Estudiante estudiante;
    private Evaluacion evaluacion;
    private boolean calificada;
    private final static double LIMITE_BASICO_1 = 8;
    private final static double LIMITE_BASICO_2 = 12;
    private final static double LIMITE_INTERMEDIO = 16;
    private Ciclo ciclo;
    private double calificacion;
    
    public Detalle_Evaluacion (String nombreEvaluacion, int aciertos, int malas, LocalTime horaEvaluacion, Evaluacion evaluacion, Estudiante estudiante) {
        
        if (nombreEvaluacion.isEmpty()) {
            throw new IllegalArgumentException("Error, la evaluacion no tiene nombre");
        }
        
        if (evaluacion == null) {
            throw new IllegalArgumentException("Error, la evaluacion no existe");
        }
        
         if (estudiante == null) {
            throw new IllegalArgumentException("Error, debe de asignar un estudiante");
        }
         
        if (horaEvaluacion == null) {
            throw new IllegalArgumentException("Error, debe de ingresar la hora de la evaluacion");
        }
        
        if (aciertos < 0 || aciertos > evaluacion.getNumeroPreguntas()) {
            throw new IllegalArgumentException("Error, no puedes tener menos de 0 aciertos");
            
        }
        
        if (malas < 0 || malas > evaluacion.getNumeroPreguntas()) {
            throw new IllegalArgumentException("Error, no puedes tener menos de 0 malas");
            
        }
        
        if (aciertos + malas > evaluacion.getNumeroPreguntas()) {
            throw new IllegalArgumentException("Error, los resultados superan el numero de preguntas");
            
        }
        
        
        this.nombreEvaluacion = nombreEvaluacion;
        this.aciertos = aciertos;
        this.malas = malas;
        this.horaEvaluacion = horaEvaluacion;
        this.evaluacion = evaluacion;
        this.estudiante = estudiante;
        
        NumVacios();
    }
    
    public void NumVacios () {
        vacios = evaluacion.getNumeroPreguntas() - (aciertos + malas);
        
        if (aciertos + malas + vacios > evaluacion.getNumeroPreguntas()) {
            throw new IllegalArgumentException("Las datos no coinciden");
        }
        
    }
    
    public void Calificacion () {
        if (calificada) {
            throw new IllegalArgumentException("La evaluacion ya fue calificada");
        }
        
        if(aciertos < 0 || aciertos*4 > evaluacion.getNotaMax()){
            throw new IllegalArgumentException("Error. Los aciertos son negativos o superan la calificacion maxima");
        }
        calificacion = aciertos*4;
        this.calificada = true;
    }
   
   public double notaVigesimal(double calificacion) {
       
       if (!calificada) {
           throw new IllegalArgumentException("Primero se debe de calificar la evaluacion");
       }
       
        return (calificacion*20)/evaluacion.getNotaMax();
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
    
    public Evaluacion getEvaluacion() {
        return evaluacion;
    }
    
    public void mostrar() {
        System.out.println("Nombre de evaluacion: " + nombreEvaluacion);
        System.out.println("Estudiante: " + estudiante.getNombreCompleto());
        System.out.println("Calificacion: " + calificacion);
        System.out.println("Numero de aciertos: " + aciertos);
        System.out.println("Numero de malas: " + malas);
        System.out.println("Numero de vacios: " + vacios);
        System.out.println("Hora de Evaluacion: " + horaEvaluacion);
        System.out.println("Ciclo asignado: " + (ciclo != null ? ciclo.getNombreCiclo() : "Aun sin determinar"));
    }
}