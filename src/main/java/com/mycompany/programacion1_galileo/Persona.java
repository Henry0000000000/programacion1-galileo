package com.mycompany.programacion1_galileo;

public abstract class Persona implements Mostrable {
    protected String dni;
    protected String nombreCompleto;
    protected String direccion;
    protected String telefono;
    
    public Persona() {
        this.dni = "Sin DNI";
        this.nombreCompleto = "Sin nombres";
        this.direccion = "Sin direccion";
        this.telefono = "Sin telefono";
    }
    
    public Persona(String dni, String nombreCompleto, String direccion, String telefono) {
        setDni(dni);
        setNombreCompleto(nombreCompleto);
        setDireccion(direccion);
        setTelefono(telefono);
    }

    public void setDireccion(String direccion) {
        if (direccion != null) {
            this.direccion = direccion;
        } else {
            throw new IllegalArgumentException("Error. Ingrese una direccion valida");
        }
    }

    public void setTelefono(String telefono) {
        if (telefono != null && telefono.length() == 9)
            this.telefono = telefono;
        else
            throw new IllegalArgumentException("Error. El telefono debe tener 9 numeros y empezar con 9.");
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
    
    public String getDireccion() {
        return direccion;
    }

    public String getTelefono() {
        return telefono;
    }
    
    public abstract String getRol();
    public abstract double calcularMontoTotal();
    
    @Override
    public void mostrarDatos() {
        System.out.println("Rol: " + getRol());
        System.out.println("Nombre completo: " + getNombreCompleto());
        System.out.println("DNI: " + getDni());
        System.out.println("Direccion: " + getDireccion());
        System.out.println("Numero telefono: " + getTelefono());
    }
}
