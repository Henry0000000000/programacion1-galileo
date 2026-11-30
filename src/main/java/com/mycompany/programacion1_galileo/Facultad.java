package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Facultad {
    final static int cantidadFacultades = 3;
    private static final double RECARGO_LETRAS = 50.0;
    private String nombreFacultad;
    private List<Asignatura> asignaturas = new ArrayList<>();

    public Facultad(String nombreFacultad) {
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
        if (nombreFacultad == null || nombreFacultad.trim().isEmpty()) {
            throw new IllegalArgumentException("Error. Ingrese una facultad valida.");
        }
        String nombFac = nombreFacultad.trim().toLowerCase();
        switch (nombFac) {
            case "ingenieria":
            case "ingeniería":
                this.nombreFacultad = "Ingeniería";
                break;
            case "medicina":
                this.nombreFacultad = "Medicina";
                break;
            case "letras":
                this.nombreFacultad = "Letras";
                break;
            default:
                throw new IllegalArgumentException(
                        "Error. Facultad no valida. Solo se permite: Ingeniería, Medicina o Letras.");
        }
    }

    public String getNombreFacultad() {
        return nombreFacultad;
    }

    public double getRecargo() {
        return "Letras".equals(nombreFacultad) ? RECARGO_LETRAS : 0.0;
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
    
    public void mostrarNombreAsignaturas(){
        if (asignaturas.isEmpty()) {
            System.out.println("No tiene asignaturas.");
            return;
        }
        for (int i = 0; i < asignaturas.size(); i++) {
            System.out.print(asignaturas.get(i).getNombreAsignatura());
            System.out.print("-");
        }
    } 
    
    public void mostrarAsignaturas(){
        System.out.println("Las asignaturas que lleva esta facultad son:");
        System.out.println("--------------------------------------");
        if (asignaturas.isEmpty()) {
            System.out.println("No tiene asignaturas.");
            return;
        }
        for (Asignatura a : asignaturas) {
            a.mostrarInfo();
            System.out.println("--------------------------------------");
        }
    } 
}
