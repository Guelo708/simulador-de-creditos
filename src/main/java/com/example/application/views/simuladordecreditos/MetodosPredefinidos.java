package com.example.application.views.simuladordecreditos;

import java.util.List;

public final class MetodosPredefinidos {

    private MetodosPredefinidos() {
        // Evita instanciación
    }

    public static List<MetodoAmortizacion> todos() {
        return List.of(
                new MetodoFrances(),
                new MetodoAleman()
        // aquí puedes añadir más métodos en el futuro
        );
    }
}
