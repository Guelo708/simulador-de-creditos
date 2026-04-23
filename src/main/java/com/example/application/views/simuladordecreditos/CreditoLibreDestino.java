package com.example.application.views.simuladordecreditos;

public class CreditoLibreDestino extends Calculo {

    public CreditoLibreDestino(double tasaInteres) {
        super("Crédito Libre de Destino", "Consumo", tasaInteres);
    }

    // Método público para actualizar la tasa
    public void actualizarTasa(double nuevaTasa) {
        setTasaInteres(nuevaTasa); // usa el setter protegido del padre
    }

    @Override
    public double calcular(double monto, int meses, MetodoAmortizacion metodo) {
        return metodo.calcularCuota(monto, getTasaInteres(), meses);
    }

    @Override
    public String etiqueta(double monto, int meses) {
        return "Simulación de " + getNombre() + " para monto: " + monto + " en " + meses + " meses, "
                + "Requisito: No tiene ningun requisito específico, el dinero puede ser utilizado para cualquier fin.";

    }
}
