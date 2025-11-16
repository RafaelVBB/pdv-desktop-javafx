package com.acougue.pdv.controller;

import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.dto.ItemVendaDetalhadoDTO;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.FileWriter;
import java.time.LocalDate;
import java.util.List;

public class HistoricoVendasController {

    @FXML private DatePicker dataInicio;
    @FXML private DatePicker dataFim;
    @FXML private ChoiceBox<String> formaPagamentoChoice;
    @FXML private TextField buscaField;

    @FXML private TableView<ItemVendaDetalhadoDTO> tabela;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, String> colDataHora;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, String> colForma;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, String> colCodigo;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, String> colProduto;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, Number> colQtd;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, Number> colPreco;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, Number> colTotalItem;
    @FXML private TableColumn<ItemVendaDetalhadoDTO, Number> colVendaTotal;

    @FXML private Label totalPeriodoLabel;

    private final ObservableList<ItemVendaDetalhadoDTO> dados = FXCollections.observableArrayList();
    private final VendaDAO vendaDAO = new VendaDAO();

    @FXML
    public void initialize() {
        tabela.setItems(dados);

        colDataHora.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDataHora()));
        colForma.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getFormaPagamento()));
        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigoBarras()));
        colProduto.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNomeProduto()));
        colQtd.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getQuantidade()));
        colPreco.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getPrecoUnitario()));
        colTotalItem.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getTotalItem()));
        colVendaTotal.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().getTotalVenda()));

        formaPagamentoChoice.setItems(FXCollections.observableArrayList("Todos", "Dinheiro", "Cartão Débito", "Cartão Crédito", "PIX", "Fiado"));
        formaPagamentoChoice.setValue("Todos");

        // filtros padrão: hoje
        LocalDate hoje = LocalDate.now();
        dataInicio.setValue(hoje);
        dataFim.setValue(hoje);

        filtrar();
    }

    @FXML
    public void filtrar() {
        LocalDate inicio = dataInicio.getValue();
        LocalDate fim = dataFim.getValue();
        String forma = formaPagamentoChoice.getValue();
        String busca = buscaField.getText();

        List<ItemVendaDetalhadoDTO> lista = vendaDAO.listarItensDetalhados(inicio, fim, forma, busca);
        dados.setAll(lista);

        double totalPeriodo = lista.stream().mapToDouble(ItemVendaDetalhadoDTO::getTotalItem).sum();
        totalPeriodoLabel.setText(String.format("R$ %.2f", totalPeriodo));
    }

    @FXML
    public void limparFiltros() {
        buscaField.clear();
        formaPagamentoChoice.setValue("Todos");
        filtrar();
    }

    @FXML
    public void exportarCsv() {
        try {
            String nome = "historico_vendas.csv";
            try (FileWriter fw = new FileWriter(nome)) {
                fw.write("data_hora,forma_pagamento,codigo_barras,nome_produto,quantidade,preco_unitario,total_item,total_venda\n");
                for (ItemVendaDetalhadoDTO d : dados) {
                    fw.write(String.format("%s,%s,%s,%s,%d,%.2f,%.2f,%.2f\n",
                            d.getDataHora(), d.getFormaPagamento(), d.getCodigoBarras(), d.getNomeProduto(),
                            d.getQuantidade(), d.getPrecoUnitario(), d.getTotalItem(), d.getTotalVenda()));
                }
            }
            alert("Exportado", "Arquivo historico_vendas.csv gerado.");
        } catch (Exception e) {
            e.printStackTrace();
            alert("Erro", "Não foi possível exportar o CSV.");
        }
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
