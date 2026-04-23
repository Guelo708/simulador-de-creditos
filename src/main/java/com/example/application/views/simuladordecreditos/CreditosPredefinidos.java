package com.example.application.views.simuladordecreditos;

import java.util.List;

public final class CreditosPredefinidos {

    private CreditosPredefinidos() {
        // Evita instanciación
    }

    public static List<Calculo> todos() {
        return List.of(
                new CreditoVehiculo(0.22),
                new CreditoCompraCartera(0.12),
                new CreditoLibreDestino(0.30)
        // aquí puedes añadir más créditos en el futuro
        );
    }
}
