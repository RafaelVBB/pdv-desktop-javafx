package com.acougue.pdv.controller;

import com.acougue.pdv.dao.FiadoDAO;
import com.acougue.pdv.model.Fiado;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FiadoController {

    @FXML private TableView<Fiado> tabelaFiado;
    @FXML private TableColumn<Fiado, String> colNome;
    @FXML private TableColumn<Fiado, Double> colValor;
    @FXML private TableColumn<Fiado, String> colDataVenda;
    @FXML private TableColumn<Fiado, String> colVencimento;
    @FXML private TableColumn<Fiado, String> colStatus;

    private final FiadoDAO dao = new FiadoDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colValor.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getValor()).asObject());
        colDataVenda.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getDataVenda().toString()));
        colVencimento.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getVencimento().toString()));
        colStatus.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().isPago() ? "Pago" : "Pendente"));

        atualizarTabela();
    }

    private void atualizarTabela() {
        tabelaFiado.setItems(FXCollections.observableArrayList(dao.listarPendentes()));
    }

    @FXML
    public void marcarComoPago() {
        Fiado selecionado = tabelaFiado.getSelectionModel().getSelectedItem();
        if (selecionado != null && !selecionado.isPago()) {
            dao.marcarComoPago(selecionado.getId());
            atualizarTabela();
        }
    }
}
