package com.example.application.views.simuladordecreditos;

public class CreditoVehiculo extends Calculo {

    public CreditoVehiculo(double tasaInteres) {
        super("Crédito Vehículo", "Consumo", tasaInteres);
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
                + "Requisito: prenda a favor de la entidad financiera";
    }
}
