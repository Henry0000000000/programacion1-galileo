package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Docente extends Persona {
    private static int contadorDocentes = 0;
    private String especialidad;
    private List<Asignatura> asignaturas = new ArrayList<>();
    private List<Clase> clases = new ArrayList<>();
    
    public Docente(){
        super();
        contadorDocentes++;
    }
    
    public Docente(String dni, String nombreCompleto){
        super();
        setDni(dni);
        setNombreCompleto(nombreCompleto);
        contadorDocentes++;
    }
    
    public Docente(String dni, String nombreCompleto, String direccion, String telefono, String especialidad){
        super(dni, nombreCompleto, direccion, telefono);
        setEspecialidad(especialidad);
        contadorDocentes++;
    }

    public void setEspecialidad(String especialidad) {
        if(especialidad == null)
            throw new IllegalArgumentException("Error. Agregar una especialidad valida.");
        else
            this.especialidad = especialidad;
    }

    public String getEspecialidad() {
        return especialidad;
    }
    
    public static int getContadorDocentes() {
        return contadorDocentes;
    }
    
    public List<Asignatura> getAsignaturas() {
        return Collections.unmodifiableList(asignaturas);
    }
    
    public List<Clase> getClases() {
        return Collections.unmodifiableList(clases);
    }
    
    public void agregarAsignatura(Asignatura asignatura) {
        if (asignatura == null) {
            throw new IllegalArgumentException("Error. Ingrese una asignatura valida.");
        }
        if (!asignaturas.contains(asignatura)) {
            asignaturas.add(asignatura);
            asignatura.agregarDocente(this);
        }
    }

    public void quitarAsignatura(Asignatura asignatura) {
        if (asignaturas.remove(asignatura)) {
            asignatura.quitarDocente(this);
        }
    }
    
    public void agregarClase(Clase clase) {
        if (clase == null) {
            throw new IllegalArgumentException("Error. Ingrese una clase valida.");
        }
        if (!clases.contains(clase)) {
            clases.add(clase);
            clase.setDocenteAsignado(this);
        }
    }

    public void quitarClase(Clase clase) {
        if (clases.remove(clase)) {
            clase.retirarDocente();
        }
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Especialidad: " + getEspecialidad());
    }
    
    @Override
    public String toString() {
        return "Docente{dni=" + dni + ", nombreCompleto=" + nombreCompleto
                + ", telefono=" + telefono + ", especialidad=" + especialidad + "}";
    }
}
