package com.example.application.views.simuladordecreditos;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Simulador de Créditos")
@Route(value = "simulador")
public class SimuladordeCreditosView extends VerticalLayout {

    private final ComboBox<Calculo> lineaBox;
    private final ComboBox<MetodoAmortizacion> metodoBox;
    private final NumberField montoField;
    private final NumberField mesesField;
    private final Span cuotaBox;
    private final Span tasaBox;
    private final Span anotacionBox;
    private final Button calcularBtn;

    public SimuladordeCreditosView() {
        H2 titulo = new H2("Crediya S.A");

        // ComboBox de créditos (automático)
        lineaBox = new ComboBox<>("Línea de crédito");
        lineaBox.setItems(CreditosPredefinidos.todos());
        lineaBox.setItemLabelGenerator(Calculo::getNombre);

        // ComboBox de métodos de amortización (automático)
        metodoBox = new ComboBox<>("Método de amortización");
        metodoBox.setItems(MetodosPredefinidos.todos());
        metodoBox.setItemLabelGenerator(m -> {
            if (m == null) {
                return "";
            }
            if (m instanceof MetodoFrances) {
                return "Francés";
            }
            if (m instanceof MetodoAleman) {
                return "Alemán";
            }
            return m.getClass().getSimpleName();
        });

        // Campos de entrada
        montoField = new NumberField("Monto del crédito");
        mesesField = new NumberField("Número de meses");

        // Resultados
        cuotaBox = new Span();
        tasaBox = new Span();
        anotacionBox = new Span();

        // Botón calcular
        calcularBtn = new Button("Calcular", e -> {
            double monto = montoField.getValue();
            int meses = mesesField.getValue().intValue();

            Calculo credito = lineaBox.getValue();
            MetodoAmortizacion metodo = metodoBox.getValue();

            if (credito != null && metodo != null) {
                double cuota = credito.calcular(monto, meses, metodo);
                cuotaBox.setText("La cuota del crédito es: $" + cuota);
                tasaBox.setText("Tasa de interés anual: " + credito.getTasaInteres());
                anotacionBox.setText(credito.etiqueta(monto, meses));
            } else {
                cuotaBox.setText("Por favor selecciona crédito y método.");
            }
        });

        // Layout
        add(titulo, lineaBox, metodoBox, montoField, mesesField, calcularBtn, cuotaBox, tasaBox, anotacionBox);
    }
}
