package com.acougue.pdv.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BalancaController {

    @FXML private TextField pesoField;
    @FXML private Label resultadoLabel;

    @FXML
    public void confirmarPeso() {
        try {
            double peso = Double.parseDouble(pesoField.getText());
            resultadoLabel.setText(String.format("Peso confirmado: %.3f kg", peso));
            pesoField.clear();
        } catch (Exception e) {
            resultadoLabel.setText("Peso inválido. Digite um número.");
        }
    }
}
