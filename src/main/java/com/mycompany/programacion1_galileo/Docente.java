package com.mycompany.programacion1_galileo;
public class Docente extends Persona {
    private static int contadorDocentes = 0;
    private String telefono;
    //private List<Asignatura> asignaturaDicta;
    
    public Docente(){
        super();
        telefono = "Sin telefono";
        contadorDocentes++;
    }
    
    public Docente(String dni){
        super(dni, "Sin nombres");
        telefono = "Sin telefono";
        contadorDocentes++;
    }
    
    public Docente(String dni, String nombreCompleto){
        setDni(dni);
        setNombreCompleto(nombreCompleto);
        telefono = "Sin telefono";
        contadorDocentes++;
    }
    
    public Docente(String dni, String nombreCompleto, String telefono){
        setDni(dni);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        contadorDocentes++;
    }

    public void setTelefono(String telefono) {
        if(telefono.length() == 9 && telefono.startsWith("9"))
            this.telefono = telefono;
        else
            throw new IllegalArgumentException("Error. El telefon debe tener 9 numeros y empezar con 9."); 
    }

    public String getTelefono() {
        return telefono;
    }
    
    public void mostrarInfo() {
        super.mostrarDatos();
        System.out.println("Telefono del docente: " + getTelefono());
    }
}
