package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Asignatura {
    private String nombreAsignatura;
    private int horasSemanales;
    private List<Docente> docentes;
    private List<Ciclo> ciclos;
    
    public Asignatura(String nombreAsignatura, int horasSemanales){
        setNombreAsignatura(nombreAsignatura);
        setHorasSemanales(horasSemanales);
        docentes = new ArrayList<>();
        ciclos = new ArrayList<>();
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        if (nombreAsignatura == null) {
            throw new IllegalArgumentException("Error. Ingrese un nombre de asignatura valido.");
        }
        this.nombreAsignatura = nombreAsignatura;
    }

    public void setHorasSemanales(int horasSemanales) {
        if (horasSemanales <= 0) {
            throw new IllegalArgumentException("Error. Las horas semanales deben ser mayores a 0.");
        }
        this.horasSemanales = horasSemanales;
    }
    
    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public int getHorasSemanales() {
        return horasSemanales;
    }

    public List<Docente> getDocentes() {
        return Collections.unmodifiableList(docentes);
    }

    public List<Ciclo> getCiclos() {
        return Collections.unmodifiableList(ciclos);
    }
    
    public void agregarDocente(Docente docente) {
        if (docente == null) {
            throw new IllegalArgumentException("Error. Ingrese un docente valido");
        }
        if (!docentes.contains(docente)) {
            docentes.add(docente);
            docente.agregarAsignatura(this);
        }
    }
    
    public void quitarDocente(Docente docente) {
        if (docentes.remove(docente)) {
            docente.quitarAsignatura(this);
        }
    }
    
    public void agregarCiclo(Ciclo ciclo) {
        if (ciclo == null) {
            throw new IllegalArgumentException("Error. Ingrese un ciclo valido.");
        }
        if (!ciclos.contains(ciclo)) {
            ciclos.add(ciclo);
        }
    }
    
    public void quitarCiclo(Ciclo ciclo) {
        if (ciclo == null) {
            throw new IllegalArgumentException("Error. Ingrese un ciclo valido.");
        }
        ciclos.remove(ciclo);
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre asignatura: " + getNombreAsignatura());
        System.out.println("Horas Semanales que se dicta: "+ getHorasSemanales());
    }
    
    @Override
    public String toString() {
        return nombreAsignatura + " (" + horasSemanales + " hrs)";
    }
}
