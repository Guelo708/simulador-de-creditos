package com.example.application.views.simuladordecreditos;

public class MetodoFrances implements MetodoAmortizacion {

   @Override
    public double calcularCuota(double monto, double tasa, int meses) {
        double tasaMensual = (tasa / 12) ;
        double cuotaRedondeada = Math.round(((monto * tasaMensual) / (1 - Math.pow(1 + tasaMensual, (double) -meses))) * 100.0) / 100.0;
        return cuotaRedondeada;
    }


}
