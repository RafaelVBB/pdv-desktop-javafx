package com.acougue.pdv.controller;

import com.acougue.pdv.dao.CustoDAO;
import com.acougue.pdv.model.CustoMensal;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class CustoController {

    @FXML private TextField descricaoField;
    @FXML private TextField valorField;
    @FXML private DatePicker dataCusto;

    @FXML
    public void registrarCusto() {
        try {
            String descricao = descricaoField.getText();
            double valor = Double.parseDouble(valorField.getText());
            String data = dataCusto.getValue().toString();

            CustoMensal custo = new CustoMensal(descricao, valor, data);
            CustoDAO dao = new CustoDAO();
            dao.inserir(custo);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Custo");
            alert.setHeaderText(null);
            alert.setContentText("Custo salvo com sucesso!");
            alert.showAndWait();

            descricaoField.clear();
            valorField.clear();
            dataCusto.setValue(null);
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText(null);
            alert.setContentText("Erro ao salvar custo.");
            alert.showAndWait();
        }
    }
}
