package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Facultad {
    final static int cantidadFacultades = 3;
    private String nombreFacultad;
    private List<Asignatura> asignaturas = new ArrayList<>();
    
    public Facultad(String nombreFacultad){
        setNombreFacultad(nombreFacultad);
    }

    public Facultad(String nombreFacultad, Asignatura... asignaturas) {
        setNombreFacultad(nombreFacultad);
        if (asignaturas != null) {
            for (Asignatura a : asignaturas) {
                agregarAsignatura(a);
            }
        }
    }
    public void setNombreFacultad(String nombreFacultad) {
        if(nombreFacultad == null)
            throw new IllegalArgumentException("Error. Ingrese una facultad valida");
        else
            this.nombreFacultad = nombreFacultad;
    }
    
    public String getNombreFacultad() {
            return nombreFacultad;
    }

    public static int getCantidadFacultades() {
        return cantidadFacultades;
    }

    public void agregarAsignatura(Asignatura asignatura) {
        if (asignatura == null) {
            throw new IllegalArgumentException("Error. Ingrese una asignatura válida");
        }
        if (!asignaturas.contains(asignatura)) {
            asignaturas.add(asignatura);
        }
    }
    
    public boolean eliminarAsignatura(Asignatura asignatura) {
        if (asignatura == null) {
            throw new IllegalArgumentException("Error, ingrese una asignatura válida");
        }
        return asignaturas.remove(asignatura);
    }

    public List<Asignatura> getAsignaturas() {
        return Collections.unmodifiableList(asignaturas);
    }
    
}
