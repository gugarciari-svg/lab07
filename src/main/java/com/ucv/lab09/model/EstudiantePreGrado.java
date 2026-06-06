package com.ucv.lab09.model;

public class EstudiantePreGrado extends Estudiante {
    private String categoria; // "A" o "B"
    private double promedioPonderado;
    private String colegioProcedencia; // "Estatal" o "Particular"
    private static int contador = 1; // Para autogenerar el código EPRE...

    // Constructor
    public EstudiantePreGrado(String apellidos, String nombres, String semestreIngreso,
                              String categoria, double promedioPonderado, String colegioProcedencia) {
        // Llama al padre y genera el código automáticamente
        super(generarCodigo(), apellidos, nombres, semestreIngreso);
        this.categoria = categoria;
        this.promedioPonderado = promedioPonderado;
        this.colegioProcedencia = colegioProcedencia;
    }

    private static String generarCodigo() {
        return String.format("EPRE%04d", contador++);
    }

    @Override
    public double calcularPagoParcial() {
        if (categoria.equalsIgnoreCase("A")) {
            if (colegioProcedencia.equalsIgnoreCase("Estatal")) {
                return 320.0;
            } else {
                return 450.0;
            }
        } else if (categoria.equalsIgnoreCase("B")) {
            if (colegioProcedencia.equalsIgnoreCase("Estatal")) {
                return 300.0;
            } else {
                return 420.0;
            }
        }
        return 0.0;
    }

    @Override
    public double calcularDescuento() {
        if (promedioPonderado > 13) {
            return calcularPagoParcial() * 0.08; // 8% de descuento
        }
        return 0.0; // 0% de descuento
    }

    @Override
    public String mostrarInfo() {
        return "--- ESTUDIANTE PREGRADO ---\n" +
                super.mostrarInfo() +
                "\nCategoría: " + categoria +
                "\nColegio de Procedencia: " + colegioProcedencia +
                "\nPromedio Ponderado: " + promedioPonderado +
                "\nPago Parcial: S/ " + calcularPagoParcial() +
                "\nDescuento: S/ " + calcularDescuento() +
                "\nPago Final: S/ " + calcularPagoFinal();
    }

    // Getters y Setters
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public double getPromedioPonderado() { return promedioPonderado; }
    public void setPromedioPonderado(double promedioPonderado) { this.promedioPonderado = promedioPonderado; }

    public String getColegioProcedencia() { return colegioProcedencia; }
    public void setColegioProcedencia(String colegioProcedencia) { this.colegioProcedencia = colegioProcedencia; }
}