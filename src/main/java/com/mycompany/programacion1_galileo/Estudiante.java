package com.mycompany.programacion1_galileo;

public class Estudiante extends Persona {
    
    private static int contadorEstudiantes = 0;

    private String carrera;
    private boolean becado;
    
    //Constructorpor defecto
    public Estudiante() {
        super();
        contadorEstudiantes++;
    }
    
    //Constructor parametrizado
    public Estudiante(String dni, String nombreCompleto, String carrera, boolean becado) {
        super(dni, nombreCompleto);
        setCarrera(carrera);
        this.becado = becado;
        contadorEstudiantes++;
    }
    
    public String getCarrera() {
        return carrera;
    }
    
    public void setCarrera(String carrera) {
        if (carrera != null) {
            this.carrera = carrera;
        } else {
            this.carrera = "No asignado";
        }
    }
    
    public boolean getBecado() {
        return becado;
    }
    
    public void setBecado(boolean becado) {
        this.becado = becado;
    }
    
    public void aplicarBeca(){
        becado = true;
    }
    
    public void retirarBeca(){
        becado = false;
    }
    
    public static int getContadorEstudiantes() {
        return contadorEstudiantes;
    }
    
    public void mostrarInfo() {
        super.mostrarDatos();
        System.out.println("Carrera del estudiante: " + getCarrera());
        System.out.println("El estudiante es becado?: " + getBecado());
    }
}
