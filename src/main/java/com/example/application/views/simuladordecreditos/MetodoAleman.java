package com.example.application.views.simuladordecreditos;

public class MetodoAleman implements MetodoAmortizacion {

    @Override

    public double calcularCuota(double monto, double tasa, int meses) {
        double tasaMes = tasa / 12;
        double amortizacionConstante = monto / meses;
        double interesesPrimerMes = monto * tasaMes;
        double cuotaRedondeada = Math.round((amortizacionConstante + interesesPrimerMes) * 100.0) / 100.0;
        return cuotaRedondeada;
    }

}
