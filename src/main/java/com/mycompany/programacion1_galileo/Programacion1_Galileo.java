package com.mycompany.programacion1_galileo;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
public class Programacion1_Galileo {

    public static void main(String[] args) {
        Ciclo c1 = new Ciclo("INTERMEDIO", "Tarde");
        Asignatura a1 = new Asignatura("Algebra", 3);
        Asignatura a2 = new Asignatura("RM", 2);
        Asignatura a3 = new Asignatura("Lenguaje", 2);
        Asignatura a4 = new Asignatura("Economia", 2);
        Asignatura a5 = new Asignatura("RV", 2);
        Asignatura a6 = new Asignatura("Aritmetica", 3);
        Asignatura a7 = new Asignatura("Fisica", 3);
        Asignatura a8 = new Asignatura("Quimica", 2);
        
        Facultad f1 = new Facultad("Ingenieria", a1, a2, a3, a4, a5, a6, a7, a8);
        
        Estudiante e1 = new Estudiante("61171561", "Romero Diaz Yonathan", "Chimbote-2deMayo", "991310343", "Sistemas", f1);
        e1.matricular("C-39", c1);
        
        Evaluacion ev1 = new Evaluacion("EV-021", "Simulacro", LocalDate.of(2026, 12, 30), 20, 2);
        Detalle_Evaluacion d1 = new Detalle_Evaluacion("Simulacro", 15, 3, LocalTime.of(9, 30), ev1, e1);
        
        Pago pagoMat1 = new Pago(1001, e1.getMatricula(), "Yape");
        pagoMat1.generarComprobante();
        
        Aula au1 = new Aula("AU-02", 40, true);
        
        Docente do1 = new Docente("45896321", "Carlos Mendoza Ruiz", "Av. Pardo 450", "987654321", "Matematicas y Fisica");
        do1.agregarAsignatura(a1);
        do1.agregarAsignatura(a7);
        
        c1.programarClase(1, LocalTime.of(14, 0), 3, "Lunes", a1, do1, au1);
        c1.programarClase(2, LocalTime.of(17, 0), 2, "Miercoles", a7, do1, au1);
        
        c1.getClase(1).mostrarInfo();
        System.out.println("-------------------------------------");
        c1.getClase(2).mostrarInfo();
        System.out.println("-------------------------------------");
        
        System.out.println("--- UPCASTING ---");
        Persona personaEstudiante = e1;
        Persona personaDocente = do1;
        Mostrable mostrableEstudiante = e1;
        Mostrable mostrableDocente = do1;
        Matriculable matriculable = e1;
        Asistible asistible = do1;
        Contratable contratable = do1;
        
        List<Persona> personas = new ArrayList<>();
        personas.add(personaEstudiante);
        personas.add(personaDocente);
        
        for (Persona p : personas){
            System.out.println("Rol (polimorfismo): " + p.getRol());
            p.mostrarConSeparador();
        }
        
        System.out.println("Matrícula via Matriculable: " + (matriculable.getMatricula() != null ? matriculable.getMatricula().getCodigoMatricula() : "Sin matricula"));
        System.out.println("Horas via Asistible: " + asistible.horasCumplidas());
        System.out.println("Contratos via Contratable: " + contratable.getContratos().size());
        System.out.println("-------------------------------------");

        System.out.println("--- DOWNCASTING SEGURO ---");
        for (Persona p : personas) {
            if (p instanceof Estudiante estudiante) {
                System.out.println("Downcasting a Estudiante: " + estudiante.getNombreCompleto());
                System.out.println("Carrera: " + estudiante.getCarrera());
                System.out.println("Facultad: " + estudiante.getFacultad().getNombreFacultad());
                System.out.println("Ciclo: " + (estudiante.getCiclo() != null ? estudiante.getCiclo().getNombreCiclo() : "Sin matricula"));
            } else if (p instanceof Docente docente) {
                System.out.println("Downcasting a Docente: " + docente.getNombreCompleto());
                System.out.println("Especialidad: " + docente.getEspecialidad());
                docente.mostrarAsignaturasDocente();
                System.out.println("Clases programadas: " + docente.getClases().size());
            } else {
                System.out.println("La persona no es Estudiante ni Docente.");
            }
            System.out.println("-------------------------------------");
        }

        if (personaDocente instanceof Estudiante) {
            System.out.println("El docente es un estudiante.");
        } else {
            System.out.println("Downcasting evitado: el docente no puede convertirse en Estudiante.");
        }

        if (mostrableEstudiante instanceof Persona persona && persona instanceof Estudiante estudiante) {
            System.out.println("Desde Mostrable se recupero al estudiante: " + estudiante.getNombreCompleto());
        }

        if (mostrableDocente instanceof Docente docente) {
            System.out.println("Desde Mostrable se recupero al docente: " + docente.getNombreCompleto());
            for (Clase clase : docente.getClases()) {
                System.out.println("Clase: " + clase.getCodigoClase() + " - " + clase.getDia());
            }
        }

        if (asistible instanceof Docente docente) {
            System.out.println("Desde Asistible se recupero al docente: " + docente.getNombreCompleto());
        }
    }
}

