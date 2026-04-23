package com.example.application.views.simuladordecreditos;

public abstract class Calculo implements ICalculo {
    private String nombre;
    private String categoria;
    private double tasaInteres;

    public Calculo(String nombre, String categoria, double tasaInteres) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (tasaInteres <= 0) {
            throw new IllegalArgumentException("La tasa de interés debe ser positiva");
        }
        this.nombre = nombre;
        this.categoria = categoria;
        this.tasaInteres = tasaInteres;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public String getCategoria() {
        return categoria;
    }

    public double getTasaInteres() {
        return tasaInteres;
    }

    // Setter protegido: solo hijas o clases del mismo paquete lo pueden usar
    protected void setTasaInteres(double tasaInteres) {
        if (tasaInteres <= 0) {
            throw new IllegalArgumentException("La tasa de interés debe ser positiva");
        }
        this.tasaInteres = tasaInteres;
    }

    // Método abstracto: cada crédito define cómo calcular usando un método de amortización
    @Override
    public abstract double calcular(double monto, int meses, MetodoAmortizacion metodo);
}
