package com.mycompany.programacion1_galileo;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Contrato {
    private String codigoContrato;
    private final Docente docente;              // Asociación (0..* a 1)
    private double sueldoHora;
    private int horasTotales;                   // Horas que debe cumplir por contrato
    private LocalDate fechaContrato;
    private List<Pago> pagos = new ArrayList<>(); // Agregación (1 a 0..*)

    public Contrato(String codigoContrato, Docente docente, double sueldoHora,
                    int horasTotales, LocalDate fechaContrato) {
        setCodigoContrato(codigoContrato);
        if (docente == null) {
            throw new IllegalArgumentException("Error. El docente no puede ser nulo.");
        }
        this.docente = docente;
        setSueldoHora(sueldoHora);
        setHorasTotales(horasTotales);
        setFechaContrato(fechaContrato);
        docente.agregarContrato(this);
    }

    public Contrato(String codigoContrato, Docente docente, double sueldoHora, int horasTotales) {
        this(codigoContrato, docente, sueldoHora, horasTotales, LocalDate.now());
    }

    public void setCodigoContrato(String codigoContrato) {
        if (codigoContrato == null || codigoContrato.trim().isEmpty()) {
            throw new IllegalArgumentException("Error. Ingrese un codigo de contrato valido.");
        }
        this.codigoContrato = codigoContrato;
    }

    public void setSueldoHora(double sueldoHora) {
        if (sueldoHora <= 0) {
            throw new IllegalArgumentException("Error. El sueldo por hora debe ser mayor a 0.");
        }
        this.sueldoHora = sueldoHora;
    }

    public void setHorasTotales(int horasTotales) {
        if (horasTotales <= 0) {
            throw new IllegalArgumentException("Error. Las horas totales deben ser mayores a 0.");
        }
        this.horasTotales = horasTotales;
    }

    public void setFechaContrato(LocalDate fechaContrato) {
        if (fechaContrato == null) {
            throw new IllegalArgumentException("Error. Ingrese una fecha de contrato valida.");
        }
        this.fechaContrato = fechaContrato;
    }

    public String getCodigoContrato() {
        return codigoContrato;
    }

    public Docente getDocente() {
        return docente;
    }

    public double getSueldoHora() {
        return sueldoHora;
    }

    public int getHorasTotales() {
        return horasTotales;
    }

    public LocalDate getFechaContrato() {
        return fechaContrato;
    }

    public int getHorasCumplidas() {
        return docente.horasCumplidas();
    }

    public int getHorasPendientes() {
        return Math.max(0, horasTotales - getHorasCumplidas());
    }

    public double calcularMontoPactado() {
        return horasTotales * sueldoHora;
    }

    public double calcularMontoAPagar() {
        int horasPagables = getHorasCumplidas();
        return horasPagables * sueldoHora;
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

    public void mostrarDatos() {
        System.out.println("--- CONTRATO DOCENTE ---");
        System.out.println("Código: " + codigoContrato);
        System.out.println("Docente: " + docente.getNombreCompleto() + " (DNI: " + docente.getDni() + ")");
        System.out.println("Fecha de contrato: " + fechaContrato);
        System.out.printf("Sueldo por hora: S/ %.2f%n", sueldoHora);
        System.out.println("Horas pactadas: " + horasTotales
                + " | Horas cumplidas: " + getHorasCumplidas()
                + " | Horas pendientes: " + getHorasPendientes());
        System.out.printf("Monto pactado: S/ %.2f | Monto a pagar (según horas cumplidas): S/ %.2f%n",
                calcularMontoPactado(), calcularMontoAPagar());
    }
}