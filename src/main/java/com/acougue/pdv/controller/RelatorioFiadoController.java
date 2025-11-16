package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ClienteDAO;
import com.acougue.pdv.model.Cliente;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class RelatorioFiadoController {

    @FXML private TableView<Cliente> tabelaFiado;
    @FXML private TableColumn<Cliente, String> colNome;
    @FXML private TableColumn<Cliente, Double> colSaldo;

    private final ClienteDAO dao = new ClienteDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colSaldo.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getSaldoFiado()).asObject());

        tabelaFiado.setItems(FXCollections.observableArrayList(
                dao.listar().stream().filter(c -> c.getSaldoFiado() > 0).toList()
        ));
    }
}
