package com.mycompany.programacion1_galileo;
import java.time.LocalTime;

public class Clase {
    private String codigoClase;
    private LocalTime horaInicio;
    private int duracion;
    private String dia;
    private Asignatura asignatura;
    private final Ciclo ciclo;
    private Docente docenteAsignado;
    private Aula aula;
    
    
    Clase(String codigoClase, Ciclo ciclo){
        setCodigoClase(codigoClase);
        duracion = 0;
        dia = "Sin dia.";
        asignatura = null;
        this.ciclo = ciclo;
    }
    
    Clase(String codigoClase, LocalTime horaInicio, int duracion, String dia, Asignatura asignatura, Ciclo ciclo){
        setCodigoClase(codigoClase);
        setHoraInicio(horaInicio);
        setDuracion(duracion);
        setDia(dia);
        setAsignatura(asignatura);
        this.ciclo = ciclo;
    }
    
    Clase(String codigoClase, LocalTime horaInicio, int duracion, String dia, Asignatura asignatura, Docente docenteAsignado, Aula aula, Ciclo ciclo){
        setCodigoClase(codigoClase);
        setHoraInicio(horaInicio);
        setDuracion(duracion);
        setDia(dia);
        setAsignatura(asignatura);
        setDocenteAsignado(docenteAsignado);
        setAula(aula);
        this.ciclo = ciclo;
    }

    public void setCodigoClase(String codigoClase) {
        if(codigoClase != null)
            this.codigoClase = codigoClase;
        else
            throw new IllegalArgumentException("Error. Ingrese un codigo.");
    }

    public void setHoraInicio(LocalTime horaInicio) {
        if(horaInicio != null)
            this.horaInicio = horaInicio;
        else
            throw new IllegalArgumentException("Error. Ingrese una hora correcta.");
    }

    public void setDuracion(int duracion) {
        if(duracion > 0)
            this.duracion = duracion;
        else
            throw new IllegalArgumentException("Error. Ingrese una duracion correcta.");
    }
    
    public void setDia(String dia){
        if(dia != null)
            this.dia = dia;
        else
            throw new IllegalArgumentException("Error. Ingrese un dia correcto.");
    }

    public void setAsignatura(Asignatura asignatura) {
        if(asignatura != null)
            this.asignatura = asignatura;
        else
            throw new IllegalArgumentException("Error. Ingrese una asignatura valida.");
    }

    public void setDocenteAsignado(Docente docenteAsignado) {
        if (docenteAsignado == null) {
            throw new IllegalArgumentException("Error. Ingrese un docente valido.");
        }
        if (asignatura != null && !docenteAsignado.getAsignaturas().contains(asignatura)) {
            throw new IllegalStateException("El docente no está habilitado para dictar " + asignatura.getNombreAsignatura());
        }
        if (this.docenteAsignado == docenteAsignado) {
            return;
        }
        if (docenteAsignado != null) {
            retirarDocente();
        }
        this.docenteAsignado = docenteAsignado;
        docenteAsignado.agregarClase(this);
    }
    
    public void retirarDocente() {
        if (this.docenteAsignado != null) {
            Docente anterior = this.docenteAsignado;
            this.docenteAsignado = null;
            anterior.quitarClase(this);
        }
    }
    
    public String getCodigoClase() {
        return codigoClase;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }
    
    public String getDia(){
        return dia;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }
    
    public Aula getAula() {
        return aula;
    }
    
    public Docente getDocenteAsignado() {
        return docenteAsignado;
    }

    public Ciclo getCiclo() {
        return ciclo;
    }
    
    public void Recuperacion(String dia){
        setDia(dia);
        System.out.println("DATOS DE LA RECUPERACION DE CLASE:");
        mostrarInfo();
    }
    
    public void Recuperacion(LocalTime horaInicio){
        setHoraInicio(horaInicio);
        System.out.println("DATOS DE LA RECUPERACION DE CLASE:");
        mostrarInfo();
    }
    
    public void Recuperacion(String dia, LocalTime horaInicio){
        setDia(dia);
        setHoraInicio(horaInicio);
        System.out.println("DATOS DE LA RECUPERACION DE CLASE:");
        mostrarInfo();
    }
    
    public void setAula(Aula aula) {
        if (aula == null) {
            throw new IllegalArgumentException("Error, ingrese una aula valida");
        }
        
        if (this.aula == aula) {
            return;
        }
        
        if(this.aula != null) {
            retirarAula();
        }
        
        this.aula = aula;
        aula.agregarClase(this);
    }
    
    public void retirarAula() {
        if (aula != null) {
            Aula anterior = aula;
            aula = null;
            anterior.quitarClase(this);
        }
    }
    
    public void mostrarInfo() {
       System.out.println("Codigo de la clase: " + getCodigoClase());
        System.out.println("Hora de inicio: " + (horaInicio != null ? horaInicio : "Sin hora"));
        System.out.println("Duracion: " + getDuracion());
        System.out.println("Dia de la clase: " + getDia());
        System.out.println("Asignatura: " + getAsignatura());
        System.out.println("Docente: " + (docenteAsignado != null ? docenteAsignado.getNombreCompleto() : "Sin docente"));
        System.out.println("Aula: " + (aula != null ? aula.getCodigoAula() : "Sin aula"));
    }
}