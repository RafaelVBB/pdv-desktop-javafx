package com.acougue.pdv.controller;

import com.acougue.pdv.dao.FinanceiroDAO;
import com.acougue.pdv.model.ContaFinanceira;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FinanceiroController {

    @FXML private TableView<ContaFinanceira> tabelaReceber;
    @FXML private TableColumn<ContaFinanceira, String> colNomeReceber;
    @FXML private TableColumn<ContaFinanceira, Double> colValorReceber;
    @FXML private TableColumn<ContaFinanceira, String> colVencimentoReceber;
    @FXML private TableColumn<ContaFinanceira, String> colStatusReceber;

    @FXML private TableView<ContaFinanceira> tabelaPagar;
    @FXML private TableColumn<ContaFinanceira, String> colNomePagar;
    @FXML private TableColumn<ContaFinanceira, Double> colValorPagar;
    @FXML private TableColumn<ContaFinanceira, String> colVencimentoPagar;
    @FXML private TableColumn<ContaFinanceira, String> colStatusPagar;

    private final FinanceiroDAO dao = new FinanceiroDAO();

    @FXML
    public void initialize() {
        colNomeReceber.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colValorReceber.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getValor()).asObject());
        colVencimentoReceber.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getVencimento().toString()));
        colStatusReceber.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().isPago() ? "Recebido" : "Pendente"));

        colNomePagar.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colValorPagar.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getValor()).asObject());
        colVencimentoPagar.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getVencimento().toString()));
        colStatusPagar.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().isPago() ? "Pago" : "Pendente"));

        atualizarTabelas();
    }

    private void atualizarTabelas() {
        tabelaReceber.setItems(FXCollections.observableArrayList(dao.listarPorTipo("Receber")));
        tabelaPagar.setItems(FXCollections.observableArrayList(dao.listarPorTipo("Pagar")));
    }

    @FXML
    public void marcarRecebido() {
        ContaFinanceira selecionada = tabelaReceber.getSelectionModel().getSelectedItem();
        if (selecionada != null && !selecionada.isPago()) {
            dao.marcarComoPago(selecionada.getId());
            atualizarTabelas();
        }
    }

    @FXML
    public void marcarPago() {
        ContaFinanceira selecionada = tabelaPagar.getSelectionModel().getSelectedItem();
        if (selecionada != null && !selecionada.isPago()) {
            dao.marcarComoPago(selecionada.getId());
            atualizarTabelas();
        }
    }
}
