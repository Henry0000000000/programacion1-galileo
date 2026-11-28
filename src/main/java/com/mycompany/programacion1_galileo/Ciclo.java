package com.mycompany.programacion1_galileo;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Ciclo {
    private String nombreCiclo;
    private final static int DURACION_SEMANAS = 12;
    private final static int CANTIDAD_CLASES = 16;
    private final static double COSTO_BASICO_1 = 1200;
    private final static double COSTO_BASICO_2 = 1300;
    private final static double COSTO_INTERMEDIO = 1400;
    private final static double COSTO_AVANZADO = 1500;
    private String turno;
    private List<Clase> clases= new ArrayList<>();
    private List<Estudiante> estudiantes = new ArrayList<>();

    public Ciclo(String nombreCiclo, String turno) {
        setNombreCiclo(nombreCiclo);
        setTurno(turno);
        crearClases();
    }
    
    private void crearClases() {
        for (int i = 1; i <= CANTIDAD_CLASES; i++) {
            clases.add(new Clase(nombreCiclo + "-C" + String.format("%02d", i), this));
        }
    }

    private void setNombreCiclo(String nombreCiclo) {
        if (nombreCiclo == null || nombreCiclo.trim().isEmpty()) {
            throw new IllegalArgumentException("Error, ingrese un nombre de ciclo valido");
        }
        this.nombreCiclo = nombreCiclo;
    }

    private void setTurno(String turno) {
        if(turno == null || turno.trim().isEmpty()) {
            throw new IllegalArgumentException("Error, ingrese un turno valido");
        }
        this.turno = turno;
    }

    public String getNombreCiclo() {
        return nombreCiclo;
    }

    public int getDuracionSemanas() {
        return DURACION_SEMANAS;
    }
    
    public int getCantidadClases() {
        return CANTIDAD_CLASES;
    }

    public static double getCOSTO_BASICO_1() {
        return COSTO_BASICO_1;
    }

    public static double getCOSTO_BASICO_2() {
        return COSTO_BASICO_2;
    }

    public static double getCOSTO_INTERMEDIO() {
        return COSTO_INTERMEDIO;
    }

    public static double getCOSTO_AVANZADO() {
        return COSTO_AVANZADO;
    }

    public String getTurno() {
        return turno;
    }
    
    public List<Clase> getClases() {
        return Collections.unmodifiableList(clases);
    }
    
    public Clase getClase(int numeroClase) {
        if (numeroClase < 1 || numeroClase > CANTIDAD_CLASES) {
            throw new IllegalArgumentException("Error, el numero de clase debe estar entre 1 y " + CANTIDAD_CLASES);
        }
        return clases.get(numeroClase - 1);
    }
    
    public void programarClase(int numeroClase, LocalTime horaInicio, int duracion, String dia, Asignatura asignatura, Docente docente, Aula aula) {
        Clase clase = getClase(numeroClase);
        clase.setHoraInicio(horaInicio);
        clase.setDuracion(duracion);
        clase.setDia(dia);
        clase.setAsignatura(asignatura);
        clase.setDocenteAsignado(docente);
        clase.setAula(aula);
    }
    
    public void agregarEstudiante(Estudiante estudiante) {
        if (estudiante == null) {
            throw new IllegalArgumentException("Error, el estudiante no puede ser nulo");
        }
        if (!estudiantes.contains(estudiante)) {
            estudiantes.add(estudiante);
            estudiante.inscripcionCiclo(this);
        }
    }
    
    public void quitarEstudiante(Estudiante estudiante) {
        if (estudiante != null) {
            estudiantes.remove(estudiante);
        }
    }
    
    public List<Estudiante> getEstudiantes() { 
        return Collections.unmodifiableList(estudiantes); 
    }
}
