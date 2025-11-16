package com.acougue.pdv.controller;

import com.acougue.pdv.dao.RelatorioDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Map;

public class RelatorioProdutosController {

    @FXML private DatePicker dataInicio;
    @FXML private DatePicker dataFim;
    @FXML private TableView<ProdutoRelatorio> tabelaProdutos;
    @FXML private TableColumn<ProdutoRelatorio, String> colProduto;
    @FXML private TableColumn<ProdutoRelatorio, Double> colQuantidade;
    @FXML private TableColumn<ProdutoRelatorio, Double> colFaturamento;
    @FXML private Label totalGeralLabel;

    private final RelatorioDAO relatorioDAO = new RelatorioDAO();

    @FXML
    public void initialize() {
        colProduto.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colQuantidade.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getQuantidade()).asObject());
        colFaturamento.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getFaturamento()).asObject());
    }

    @FXML
    public void gerarRelatorio() {
        LocalDate inicio = dataInicio.getValue();
        LocalDate fim = dataFim.getValue();

        if (inicio == null || fim == null) {
            alert("Selecione as datas", "Preencha a data inicial e final.");
            return;
        }

        Map<String, ProdutoRelatorio> mapa = relatorioDAO.relatorioPorProduto(inicio, fim);
        ObservableList<ProdutoRelatorio> lista = FXCollections.observableArrayList(mapa.values());
        tabelaProdutos.setItems(lista);

        double total = lista.stream().mapToDouble(ProdutoRelatorio::getFaturamento).sum();
        totalGeralLabel.setText(String.format("Faturamento Total: R$ %.2f", total));
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static class ProdutoRelatorio {
        private final String nome;
        private final double quantidade;
        private final double faturamento;

        public ProdutoRelatorio(String nome, double quantidade, double faturamento) {
            this.nome = nome;
            this.quantidade = quantidade;
            this.faturamento = faturamento;
        }

        public String getNome() { return nome; }
        public double getQuantidade() { return quantidade; }
        public double getFaturamento() { return faturamento; }
    }
}
