package com.example.application.views.simuladordecreditos;

public interface ICalculo {

    String getNombre();

    String getCategoria();

    double calcular(double monto, int meses, MetodoAmortizacion metodo);

    default String etiqueta(double monto, int meses) {
        return getNombre() + " aplicado a monto: " + monto + " en " + meses + " meses";
    }

}
