package com.mycompany.programacion1_galileo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Docente extends Persona implements Asistible, Contratable {
    private static int contadorDocentes = 0;
    private String especialidad;
    private List<Asignatura> asignaturas = new ArrayList<>();
    private List<Clase> clases = new ArrayList<>();
    private List<Contrato> contratos = new ArrayList<>();
    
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
    
    public void mostrarAsignaturasDocente() {
        System.out.println("Asignaturas que domina " + getNombreCompleto() + ":");
        for (Asignatura a : asignaturas) {
            System.out.println("- " + a.getNombreAsignatura());
        }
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
    
    @Override
    public void agregarContrato(Contrato contrato) {
        if (contrato == null) {
            throw new IllegalArgumentException("Error. Ingrese un contrato valido.");
        }
        if (!contratos.contains(contrato)) {
            contratos.add(contrato);
        }
    }
    
    @Override
    public List<Contrato> getContratos() {
        return Collections.unmodifiableList(contratos);
    }
    
    public void quitarClase(Clase clase) {
        if (clases.remove(clase)) {
            clase.retirarDocente();
        }
    }
    
    public List<Clase> getClases() {
        return Collections.unmodifiableList(clases);
    }

    public List<Clase> getClasesAsistidas() {
        List<Clase> asistidas = new ArrayList<>();
        for (Clase c : clases) {
            if (c.getAsistenciaDocente()) {
                asistidas.add(c);
            }
        }
        return Collections.unmodifiableList(asistidas);
    }

    public List<Clase> getClasesPendientes() {
        List<Clase> pendientes = new ArrayList<>();
        for (Clase c : clases) {
            if (!c.getAsistenciaDocente()) {
                pendientes.add(c);
            }
        }
        return Collections.unmodifiableList(pendientes);
    }
    
    @Override
    public void mostrarClasesAsistidas() {
        List<Clase> asistidas = getClasesAsistidas();
        System.out.println("Clases que dicto " + getNombreCompleto() + " :");
        if (asistidas.isEmpty()) {
            System.out.println("No tiene clases asistidas registradas.");
            return;
        }
        for (Clase c : asistidas) {
            c.mostrarInfo();
            System.out.println("-------------------------");
        }
    }

    public void mostrarClasesPendientes() {
        List<Clase> pendientes = getClasesPendientes();
        System.out.println("Clases pendientes de " + getNombreCompleto() +" :");
        if (pendientes.isEmpty()) {
            System.out.println("No tiene clases pendientes.");
            return;
        }
        for (Clase c : pendientes) {
            c.mostrarInfo();
            System.out.println("-------------------------");
        }
    }
    
    @Override
    public int horasCumplidas() {
        int totalHoras = 0;
        for (Clase c : clases) {
            totalHoras = totalHoras + c.horasDictadasDocente();
        }
        return totalHoras;
    }
    
    @Override
    public String getRol() {
        return "Docente";
    }
    
    @Override
    public double calcularMontoTotal() {
        double total = 0;
        for (Contrato c : contratos) {
            total += c.calcularMontoAPagar();
        }
        return total;
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Especialidad: " + getEspecialidad());
        System.out.println("Horas cumplidas: " + horasCumplidas());
    }
    
    @Override
    public String toString() {
        return "Docente{dni=" + dni + ", nombreCompleto=" + nombreCompleto
                + ", telefono=" + telefono + ", especialidad=" + especialidad + "}";
    }
}
