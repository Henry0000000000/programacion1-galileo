package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estudiante extends Persona {
    private static int contadorEstudiantes = 0;
    private String carrera;
    private Facultad facultad;
    private boolean becado;
    private Ciclo ciclo;
    
    //Constructorpor defecto
    public Estudiante() {
        super();
        this.becado = false;
        this.carrera = "No asignado";
        this.facultad = null;
        this.ciclo = null;
        contadorEstudiantes++;
    }
    
    //Constructor parametrizado
    public Estudiante(String dni, String nombreCompleto, String direccion, String telefono, String carrera, boolean becado, Facultad facultad, Ciclo ciclo) {
        super(dni, nombreCompleto, direccion, telefono);
        setCarrera(carrera);
        this.becado = becado;
        this.facultad = facultad;
        inscripcionCiclo(ciclo);
        contadorEstudiantes++;
    }
    
    public String getCarrera() {
            return carrera;
    }
    
    public boolean getBecado() {
        return becado;
    }
    
    public Ciclo getCiclo() {
        return ciclo;
    }
   
    public void setCarrera(String carrera) {
        if (carrera != null) {
            this.carrera = carrera;
        } else {
            this.carrera = "No asignado";
        }
    }
    
    public void setBecado(boolean becado) {
        this.becado = becado;
    }

    public void inscripcionCiclo(Ciclo nuevoCiclo) {
        if (nuevoCiclo == null) {
        throw new IllegalArgumentException("Error, el ciclo no puede ser nulo");
        }
        if (this.ciclo != nuevoCiclo) {
            if (this.ciclo != null) {
                this.ciclo.quitarEstudiante(this);
            }
            this.ciclo = nuevoCiclo;
            nuevoCiclo.agregarEstudiante(this); 
        }
    }
    
    public void aplicarBeca(){
        becado = true;
    }
    
    public void retirarBeca(){
        becado = false;
    }
    
    public static int getContadorEstudiantes() {
        return contadorEstudiantes;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Carrera a la cual postula: " + getCarrera());
        System.out.println("El estudiante es becado?: " + getBecado());
    }
}