package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aula {
    private final static int CANTIDAD_SALONES = 5;
    private String codigoAula;
    private int asientos;
    private boolean proyector;
    private List<Clase> clases = new ArrayList<>();
    
    public Aula(){
        codigoAula = "Sin codigo.";
        asientos = 0;
        proyector = false;
    }
    
    public Aula(String codigoAula, int asientos){
        setCodigoAula(codigoAula);
        setAsientos(asientos);
    }
    
    public Aula(String codigoAula, int asientos, boolean proyector){
        setCodigoAula(codigoAula);
        setAsientos(asientos);
        this.proyector = proyector;
    }

    public void setCodigoAula(String codigoAula) {
        if(codigoAula != null)
            this.codigoAula = codigoAula;
        else
            throw new IllegalArgumentException("Error. Ingrese un codigo valido.");
    }

    public void setAsientos(int asientos) {
        if(asientos > 0)
            this.asientos = asientos;
        else
            throw new IllegalArgumentException("Error. Ingrese un numero de asientos valido.");
    }

    public String getCodigoAula() {
        return codigoAula;
    }

    public int getAsientos() {
        return asientos;
    }

    public boolean getProyector() {
        return proyector;
    }
    
    public List<Clase> getClases() {
        return Collections.unmodifiableList(clases);//Lista de clases que usaran el aula
    }
    
    public void agregarClase(Clase clase) {
        if (clase == null) {
            throw new IllegalArgumentException("Error, ingrese una clase valida");
        }
        if (!clases.contains(clase)) {//Evita duplicados
            clases.add(clase);
            clase.setAula(this);
        }
    }
    
    public void quitarClase(Clase clase) {
        if (clases.remove(clase)){
            clase.retirarAula();
        }
    }
    
    public void implementacionProyector(){
        proyector = true;
    }
    
    public void aumentarAsientos(int asientosAgregados){
        asientos = asientos + asientosAgregados;
    }
    
    public void mostrarInformacion(){
        System.out.println("Codigo de aula: " + codigoAula);
        System.out.println("Asientos disponibles: " + asientos);
        System.out.println("¿Tiene proyector?: " + proyector);
        System.out.println("Clases en esta aula (" + clases.size() + "):");
        for (Clase c : clases) {
            System.out.println(" - " + c.getCodigoClase() + " | " + c.getDia() + " | " + c.getAsignatura());
        }
    }
}