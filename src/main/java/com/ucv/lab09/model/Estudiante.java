package com.ucv.lab09.model;

import java.io.Serializable;

public abstract class Estudiante implements Serializable, IDescuento {
    protected String codigo;
    protected String apellidos;
    protected String nombres;
    protected String semestreIngreso;

    // Constructor
    public Estudiante(String codigo, String apellidos, String nombres, String semestreIngreso) {
        this.codigo = codigo;
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.semestreIngreso = semestreIngreso;
    }

    public abstract double calcularPagoParcial();
    public abstract double calcularDescuento();

    public double calcularPagoFinal() {
        return calcularPagoParcial() - calcularDescuento();
    }

    public String mostrarInfo() {
        return "Código: " + codigo +
                "\nApellidos: " + apellidos +
                "\nNombres: " + nombres +
                "\nSemestre Ingreso: " + semestreIngreso;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getSemestreIngreso() { return semestreIngreso; }
    public void setSemestreIngreso(String semestreIngreso) { this.semestreIngreso = semestreIngreso; }
}