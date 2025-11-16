package com.acougue.pdv.controller;

import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.model.Venda;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class HistoricoController {

    @FXML private TableView<Venda> tabelaHistorico;
    @FXML private TableColumn<Venda, String> colData;
    @FXML private TableColumn<Venda, Double> colTotal;
    @FXML private TableColumn<Venda, String> colResumo;

    private final ObservableList<Venda> vendas = FXCollections.observableArrayList();
    private final VendaDAO dao = new VendaDAO();

    @FXML
    public void initialize() {
        colData.setCellValueFactory(v -> v.getValue().dataFormatadaProperty());
        colTotal.setCellValueFactory(v -> v.getValue().totalProperty().asObject());
        colResumo.setCellValueFactory(v -> v.getValue().resumoItensProperty());

        tabelaHistorico.setItems(vendas);
        carregarVendas();
    }

    public void carregarVendas() {
        vendas.setAll(dao.listarVendas());
    }
}
