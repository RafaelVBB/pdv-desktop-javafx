package com.acougue.pdv.controller;

import com.acougue.pdv.dao.CompraDAO;
import com.acougue.pdv.dao.FornecedorDAO;
import com.acougue.pdv.model.Fornecedor;
import com.acougue.pdv.model.ItemCompra;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.List;

public class RelatorioComprasController {

    @FXML private DatePicker dataInicio;
    @FXML private DatePicker dataFim;
    @FXML private ComboBox<Fornecedor> comboFornecedor;
    @FXML private TableView<ItemCompra> tabelaCompras;
    @FXML private TableColumn<ItemCompra, String> colProduto;
    @FXML private TableColumn<ItemCompra, Double> colQuantidade;
    @FXML private TableColumn<ItemCompra, Double> colPreco;
    @FXML private TableColumn<ItemCompra, Double> colTotal;
    @FXML private TableColumn<ItemCompra, String> colData;
    @FXML private Label totalLabel;

    private final CompraDAO compraDAO = new CompraDAO();
    private final FornecedorDAO fornecedorDAO = new FornecedorDAO();

    @FXML
    public void initialize() {
        comboFornecedor.setItems(FXCollections.observableArrayList(fornecedorDAO.listar()));

        colProduto.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getProduto()));
        colQuantidade.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getQuantidade()).asObject());
        colPreco.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getPreco()).asObject());
        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getTotal()).asObject());
        colData.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getData().toString()));
    }

    @FXML
    public void filtrar() {
        LocalDate inicio = dataInicio.getValue();
        LocalDate fim = dataFim.getValue();
        Fornecedor fornecedor = comboFornecedor.getValue();

        if (inicio == null || fim == null || fornecedor == null) {
            alert("Filtros obrigatórios", "Selecione o período e o fornecedor.");
            return;
        }

        List<ItemCompra> itens = compraDAO.listarItensPorPeriodoEFornecedor(inicio, fim, fornecedor.getId());
        tabelaCompras.setItems(FXCollections.observableArrayList(itens));

        double total = itens.stream().mapToDouble(ItemCompra::getTotal).sum();
        totalLabel.setText(String.format("Total Geral: R$ %.2f", total));
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
