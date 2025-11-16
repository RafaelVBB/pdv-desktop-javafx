package com.acougue.pdv.controller;

import com.acougue.pdv.dao.CorteCarneDAO;
import com.acougue.pdv.model.CorteCarne;
import com.acougue.pdv.util.Precificador;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CorteCarneController {

    @FXML private TextField nomeField;
    @FXML private TextField pesoField;
    @FXML private TextField custoKgField;
    @FXML private TextField margemField;
    @FXML private TextField precoFinalField;
    @FXML private CheckBox reaproveitadoBox;

    private CorteCarneDAO dao = new CorteCarneDAO();

    @FXML
    public void calcularPreco() {
        try {
            double peso = Double.parseDouble(pesoField.getText());
            double custoKg = Double.parseDouble(custoKgField.getText());
            double margem = Double.parseDouble(margemField.getText());

            double precoFinal = Precificador.calcularPrecoFinal(peso, custoKg, margem);
            precoFinalField.setText(String.format("%.2f", precoFinal));
        } catch (Exception e) {
            precoFinalField.setText("Erro");
        }
    }

    @FXML
    public void salvarCorte() {
        try {
            CorteCarne corte = new CorteCarne();
            corte.setNome(nomeField.getText());
            corte.setPeso(Double.parseDouble(pesoField.getText()));
            corte.setCustoKg(Double.parseDouble(custoKgField.getText()));
            corte.setMargem(Double.parseDouble(margemField.getText()));
            corte.setPrecoFinal(Double.parseDouble(precoFinalField.getText()));
            corte.setReaproveitado(reaproveitadoBox.isSelected());

            dao.salvar(corte);

            nomeField.clear();
            pesoField.clear();
            custoKgField.clear();
            margemField.clear();
            precoFinalField.clear();
            reaproveitadoBox.setSelected(false);
        } catch (Exception e) {
            System.out.println("Erro ao salvar corte: " + e.getMessage());
        }
    }
}
