package com.example.labfive;

import javafx.beans.binding.Bindings;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import java.text.NumberFormat;

public class HelloController {
    @FXML private TextField amountTextField;
    @FXML private Slider tipPercentageSlider;
    @FXML private Label tipPercentageLabel;
    @FXML private Label tipLabel;
    @FXML private Label totalLabel;

    private final DoubleProperty billAmount = new SimpleDoubleProperty(0.0);
    private final DoubleProperty tipPercent  = new SimpleDoubleProperty(15.0);
    private final NumberFormat currency = NumberFormat.getCurrencyInstance();

    @FXML
    private void initialize() {
        tipPercent.bind(tipPercentageSlider.valueProperty());
        tipPercentageLabel.textProperty().bind(Bindings.format("%.0f%%", tipPercent));

        amountTextField.textProperty().addListener((obs, oldV, newV) ->
                billAmount.set(parseMoney(newV)));

        var tipValue = Bindings.createDoubleBinding(
                () -> billAmount.get() * (tipPercent.get() / 100.0),
                billAmount, tipPercent);

        var totalValue = Bindings.createDoubleBinding(
                () -> billAmount.get() + tipValue.get(),
                billAmount, tipValue);

        tipLabel.textProperty().bind(Bindings.createStringBinding(
                () -> currency.format(tipValue.get()), tipValue));
        totalLabel.textProperty().bind(Bindings.createStringBinding(
                () -> currency.format(totalValue.get()), totalValue));
    }

    private double parseMoney(String s) {
        if (s == null || s.isBlank()) return 0.0;
        try { return Double.parseDouble(s.replaceAll("[,$ ]","")); }
        catch (Exception e) { return 0.0; }
    }
}

