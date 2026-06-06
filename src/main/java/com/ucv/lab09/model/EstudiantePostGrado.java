package com.ucv.lab09.model;

public class EstudiantePostGrado extends Estudiante {
    private String gradoAcademico; // "Bachiller" o "Titulado"
    private static int contador = 1; // Para autogenerar el código EPOS...

    // Constructor
    public EstudiantePostGrado(String apellidos, String nombres, String semestreIngreso, String gradoAcademico) {
        // Llama al padre y genera el código automáticamente
        super(generarCodigo(), apellidos, nombres, semestreIngreso);
        this.gradoAcademico = gradoAcademico;
    }

    private static String generarCodigo() {
        return String.format("EPOS%04d", contador++);
    }

    @Override
    public double calcularPagoParcial() {
        if (gradoAcademico.equalsIgnoreCase("Bachiller")) {
            return 400.0;
        } else if (gradoAcademico.equalsIgnoreCase("Titulado")) {
            return 350.0;
        }
        return 0.0;
    }

    @Override
    public double calcularDescuento() {
        //Los de postgrado no gozan de descuentos
        return 0.0;
    }

    @Override
    public String mostrarInfo() {
        return "--- ESTUDIANTE POSTGRADO ---\n" +
                super.mostrarInfo() +
                "\nGrado Académico: " + gradoAcademico +
                "\nPago Parcial: S/ " + calcularPagoParcial() +
                "\nDescuento: S/ " + calcularDescuento() +
                "\nPago Final: S/ " + calcularPagoFinal();
    }

    // Getters y Setters
    public String getGradoAcademico() { return gradoAcademico; }
    public void setGradoAcademico(String gradoAcademico) { this.gradoAcademico = gradoAcademico; }
}