package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Estudiante extends Persona implements Matriculable {
    private static int contadorEstudiantes = 0;
    private String carrera;
    private Facultad facultad;
    private Matricula matricula;
    
    public Estudiante(String dni, String nombreCompleto, String direccion, String telefono, String carrera, Facultad facultad) {
        super(dni, nombreCompleto, direccion, telefono);
        setCarrera(carrera);
        setFacultad(facultad);
        this.matricula = null;
        contadorEstudiantes++;
    }
    
    public Estudiante(String dni, String nombreCompleto, String direccion, String telefono, String carrera, Facultad facultad, Matricula matricula) {
        super(dni, nombreCompleto, direccion, telefono);
        setCarrera(carrera);
        setFacultad(facultad);
        this.matricula = matricula;
        contadorEstudiantes++;
    }
    
    public String getCarrera() {
            return carrera;
    }
    
    public Facultad getFacultad() {
        return facultad;
    }
    
    @Override
    public Matricula getMatricula() {
        return matricula;
    }
    
    public Ciclo getCiclo() {
        return (matricula != null) ? matricula.getCiclo() : null;
    }
    
    public void setCarrera(String carrera) {
        if (carrera != null) {
            this.carrera = carrera;
        } else {
            this.carrera = "No asignado";
        }
    }
    
    public void setFacultad(Facultad facultad) {
        if (facultad == null) {
            throw new IllegalArgumentException("Error, la facultad no puede ser nula.");
        }
        this.facultad = facultad;
    }
    
    @Override
     public void matricular(String codigoMatricula, Ciclo nuevoCiclo) {
        if (nuevoCiclo == null) {
            throw new IllegalArgumentException("Error, el ciclo no puede ser nulo.");
        }
        if (this.facultad == null) {
            throw new IllegalStateException("Error, el estudiante debe tener una facultad asignada.");
        }
        if (this.matricula != null) {
            retirarse();
        }
        this.matricula = new Matricula(codigoMatricula, this, nuevoCiclo);
        }
     
    public void inscripcionCiclo(Ciclo nuevoCiclo) {
        if (nuevoCiclo == null) {
            throw new IllegalArgumentException("Error, el ciclo no puede ser nulo.");
        }
        if (getCiclo() != nuevoCiclo) {
            String codigoAuto = "MAT-" + String.format("%04d", ++contadorEstudiantes);
            matricular(codigoAuto, nuevoCiclo);
        }
    }
    
    @Override
    public void retirarse() {
        if (this.matricula != null) {
            Matricula matAnterior = this.matricula;
            Ciclo cicloAnt = matAnterior.getCiclo();
            this.matricula = null;
            if (cicloAnt != null) {
                cicloAnt.quitarMatricula(matAnterior);
            }
        }
    }
    
    public static int getContadorEstudiantes() {
        return contadorEstudiantes;
    }
    
    @Override
    public String getRol() {
        return "Estudiante";
    }
    
    @Override
    public double calcularMontoTotal() {
        return (matricula !=null) ? matricula.getPagoTotal() : 0.0;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Carrera a la cual postula: " + getCarrera());
        System.out.println("Facultad de la carrera: " + facultad.getNombreFacultad());
        System.out.println("Ciclo matriculado: " + (getCiclo() != null ? getCiclo().getNombreCiclo() : "Sin matricula"));
        System.out.println("Asignatura que lleva: ");
        facultad.mostrarNombreAsignaturas();
        System.out.println();
    }
}