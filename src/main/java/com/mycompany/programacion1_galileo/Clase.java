package com.mycompany.programacion1_galileo;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Clase {
    private String codigoClase;
    private LocalTime horaInicio;
    private int duracion;
    private String dia;
    private LocalDate fecha;
    private Asignatura asignatura;
    private final Ciclo ciclo;
    private Aula aula;
    private Docente docenteAsignado;
    
    private boolean asistenciaDocente;
    private LocalTime horaLlegada;
    private LocalTime horaSalida;
    private List<Estudiante> estudiantesAusentes;
        
    public Clase(String codigoClase, Ciclo ciclo){
        setCodigoClase(codigoClase);
        duracion = 0;
        dia = "Sin dia.";
        asignatura = null;
        this.ciclo = ciclo;
    }
    
    public Clase(String codigoClase, LocalTime horaInicio, int duracion, String dia, LocalDate fecha, Asignatura asignatura, Aula aula, Ciclo ciclo, Docente docenteAsignado){
        setCodigoClase(codigoClase);
        setHoraInicio(horaInicio);
        setDuracion(duracion);
        setDia(dia);
        setFecha(fecha);
        setAsignatura(asignatura);
        setAula(aula);
        this.ciclo = ciclo;
        setDocenteAsignado(docenteAsignado);
    }
    
    public Clase(String codigoClase, LocalTime horaInicio, int duracion, String dia, LocalDate fecha, Asignatura asignatura, Aula aula, Ciclo ciclo, Docente docenteAsignado, boolean asistenciaDocente, LocalTime horaLlegada, LocalTime horaSalida){
        setCodigoClase(codigoClase);
        setHoraInicio(horaInicio);
        setDuracion(duracion);
        setDia(dia);
        setFecha(fecha);
        setAsignatura(asignatura);
        setAula(aula);
        this.ciclo = ciclo;
        setDocenteAsignado(docenteAsignado);     
        setHoraLlegada(horaLlegada);
        setHoraSalida(horaSalida);
        setAsistenciaDocente(asistenciaDocente);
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

    public void setFecha(LocalDate fecha) {
        if(fecha != null)
            this.fecha = fecha;
        else
            throw new IllegalArgumentException("Error. Ingrese un fecha correcta.");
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

    public void setAsistenciaDocente(boolean asistenciaDocente) {
        if(asistenciaDocente && horaLlegada == null)
            throw new IllegalArgumentException("Error. Ingrese true o false.");
        else
            this.asistenciaDocente = asistenciaDocente;
    }
    
    public void setHoraLlegada(LocalTime horaLlegada) {
        if(horaLlegada != null){
            this.horaLlegada = horaLlegada;
        }
        else
            throw new IllegalArgumentException("Error. Ingrese una hora valida");
    }

    public void setHoraSalida(LocalTime horaSalida) {
        if(horaSalida != null){
            this.horaSalida = horaSalida;
            //actualizarHorasCumplidas();
        }
        else
            throw new IllegalArgumentException("Error. Ingrese una hora valida");
    }

    public LocalTime getHoraLlegada() {
        return horaLlegada;
    }

    public LocalTime getHoraSalida() {
        return horaSalida;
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
    
    public boolean getAsistenciaDocente() {
        return asistenciaDocente;
    }  
    
    public Ciclo getCiclo() {
        return ciclo;
    }
    
    public void recuperacion(String dia){
        setDia(dia);
        System.out.println("DATOS DE LA RECUPERACION DE CLASE:");
        mostrarInfo();
    }
    
    public void recuperacion(LocalTime horaInicio){
        setHoraInicio(horaInicio);
        System.out.println("DATOS DE LA RECUPERACION DE CLASE:");
        mostrarInfo();
    }
    
    public void recuperacion(String dia, LocalDate fecha, LocalTime horaInicio){
        setDia(dia);
        setFecha(fecha);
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
    
    public void docenteAsistio(LocalTime horaLlegada, LocalTime horaSalida){
        setHoraLlegada(horaLlegada);
        setHoraSalida(horaSalida);
        setAsistenciaDocente(true);
    }
    
    public void docenteNoAsistio(){
        horaLlegada = null;
        horaSalida = null;
        setAsistenciaDocente(false);
    }
    
    public int horasDictadasDocente() {
        if (!asistenciaDocente || horaLlegada == null || horaSalida == null) {
            return 0;
        }
        return (int)Duration.between(horaLlegada, horaSalida).plusMinutes(15).toHours();
    }
    
    public void registrarInasistenciaEstudiante(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("Error. Ingrese un estudiante válido.");
        }
        if (ciclo == null || asignatura == null || 
            !Matricula.estudiantesMatriculados(ciclo, asignatura).contains(estudiante)) {
            throw new IllegalArgumentException("El estudiante no pertenece a la facultad/ciclo de esta clase.");
        }
        if (!estudiantesAusentes.contains(estudiante)) {
            estudiantesAusentes.add(estudiante);
        }
    }

    public List<Estudiante> getEstudiantesAsistentes() {
        List<Estudiante> asistentes = new ArrayList<>();
        if (ciclo != null && asignatura != null) {
            for (Estudiante e : Matricula.estudiantesMatriculados(ciclo, asignatura)) {
                if (!estudiantesAusentes.contains(e)) {
                    asistentes.add(e);
                }
            }
        }
        return Collections.unmodifiableList(asistentes);
    }
    
    public void mostrarInfo() {
       System.out.println("Codigo de la clase: " + getCodigoClase());
        System.out.println("Hora de inicio: " + (horaInicio != null ? horaInicio : "Sin hora"));
        System.out.println("Duracion: " + getDuracion());
        System.out.println("Dia de la clase: " + getDia());
        System.out.println("Fecha: " + (fecha != null ? fecha : "Sin fecha"));
        System.out.println("Asignatura: " + (asignatura != null ? asignatura.getNombreAsignatura() : "Sin asignatura"));
        System.out.println("Docente: " + (docenteAsignado != null ? docenteAsignado.getNombreCompleto() : "Sin docente"));
        System.out.println("Aula: " + (aula != null ? aula.getCodigoAula() : "Sin aula"));
        if (asistenciaDocente)
            System.out.println("Llegada: " + horaLlegada + " | Salida: " + horaSalida);
    }
}