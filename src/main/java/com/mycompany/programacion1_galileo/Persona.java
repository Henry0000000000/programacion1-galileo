
package com.mycompany.programacion1_galileo;

public class Persona {
    protected String dni;
    protected String nombreCompleto;
    
    public Persona() {
        this.dni = "Sin DNI";
        this.nombreCompleto = "Sin nombres";
    }
    
    public Persona(String dni, String nombreCompleto) {
        setDni(dni);
        setNombreCompleto(nombreCompleto);
    }
    
    public void setDni(String dni) {
        if (dni != null && dni.length() == 8) {
            this.dni = dni;
        } else {
            throw new IllegalArgumentException("Ingrese los 8 numeros del DNI");
        }
    }
    
    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto != null && !nombreCompleto.trim().isEmpty()) {
            this.nombreCompleto = nombreCompleto;
        } else {
            throw new IllegalArgumentException("Ingrese un nombre valido");
        }
    }
    
    public String getDni() {
        return dni;
    }
    
    public String getNombreCompleto() {
        return nombreCompleto;
    }
    
    public void mostrarDatos() {
        System.out.println("Nombre completo: " + nombreCompleto);
        System.out.println("DNI: " + dni);
    }
}
