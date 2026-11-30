package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Matricula {
    private String codigoMatricula;
    private final Estudiante estudiante;
    private final Ciclo ciclo;
    private final String dniEstudiante;
    private final String nombreCompletoEstudiante;
    private final double pagoTotal;
    private List<Pago> pagos = new ArrayList<>();

    Matricula(String codigoMatricula, Estudiante estudiante, Ciclo ciclo) {
        if (codigoMatricula == null || codigoMatricula.trim().isEmpty()) {
            throw new IllegalArgumentException("Error. Ingrese un codigo de matricula valido.");    
        }
        if (estudiante == null) {
            throw new IllegalArgumentException("Error. El estudiante no puede ser nulo.");
        }
        if (ciclo == null) {
            throw new IllegalArgumentException("Error. El ciclo no puede ser nulo.");
        }
        ciclo.agregarMatricula(this);
        if (estudiante.getFacultad() == null) {
            throw new IllegalStateException("Error. El estudiante debe tener una facultad asignada.");
        }
        this.codigoMatricula = codigoMatricula;
        this.estudiante = estudiante;
        this.ciclo = ciclo;
        this.dniEstudiante = estudiante.getDni();
        this.nombreCompletoEstudiante = estudiante.getNombreCompleto();
        this.pagoTotal = ciclo.getCosto() + estudiante.getFacultad().getRecargo();
    }

    public String getCodigoMatricula() {
        return codigoMatricula;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Ciclo getCiclo() {
        return ciclo;
    }
    
    public String getDni(){
        return dniEstudiante;
    }
    
    public String getDniEstudiante() {
        return dniEstudiante;
    }

    public String getNombreCompleto() {
        return nombreCompletoEstudiante;
    }

    public double getPagoTotal() {
        return pagoTotal;
    }

    public void agregarPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("Error. El pago no puede ser nulo.");
        }
        if (!pagos.contains(pago)) {
            pagos.add(pago);
        }
    }

    public List<Pago> getPagos() {
        return Collections.unmodifiableList(pagos);
    }
    
    public static List<Estudiante> estudiantesMatriculados(Ciclo ciclo, Facultad facultad) {
        List<Estudiante> matriculados = new ArrayList<>();
        if (ciclo != null && facultad != null) {
            for (Matricula m : ciclo.getMatriculas()) {
                if (m.getEstudiante() != null && m.getEstudiante().getFacultad() != null && m.getEstudiante().getFacultad().equals(facultad)) {
                    matriculados.add(m.getEstudiante());
                }
            }
        }
        return matriculados;
    }
    
    public static List<Estudiante> estudiantesMatriculados(Ciclo ciclo, Asignatura asignatura) {
        List<Estudiante> matriculados = new ArrayList<>();
        if (ciclo != null && asignatura != null) {
            for (Matricula m : ciclo.getMatriculas()) {
                if (m.getEstudiante() != null && m.getEstudiante().getFacultad() != null && m.getEstudiante().getFacultad().getAsignaturas().contains(asignatura)) {
                    matriculados.add(m.getEstudiante());
                }
            }
        }
        return matriculados;
    }
    
    public void mostrarDatos() {
        System.out.println("--- MATRÍCULA ---");
        System.out.println("Código: " + codigoMatricula);
        System.out.println("Estudiante: " + nombreCompletoEstudiante + " (DNI: " + dniEstudiante + ")");
        System.out.println("Facultad: " + estudiante.getFacultad().getNombreFacultad());
        System.out.println("Ciclo: " + ciclo.getNombreCiclo() + " | Turno: " + ciclo.getTurno());
        System.out.println("Pago total automático: S/ " + pagoTotal);
    }
}