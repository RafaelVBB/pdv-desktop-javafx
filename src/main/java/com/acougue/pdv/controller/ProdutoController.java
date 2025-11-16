package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ProdutoDAO;
import com.acougue.pdv.model.Produto;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ProdutoController {

    @FXML private TextField nomeField;
    @FXML private TextField codigoBarrasField;
    @FXML private TextField precoField;
    @FXML private TextField estoqueField;
    @FXML private TextField minimoField;
    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, String> colCodigoBarras;
    @FXML private TableColumn<Produto, String> colPreco;
    @FXML private TableColumn<Produto, String> colEstoque;
    @FXML private TableColumn<Produto, String> colMinimo;

    private final ObservableList<Produto> produtos = FXCollections.observableArrayList();
    private final ProdutoDAO dao = new ProdutoDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> data.getValue().nomeProperty());
        colCodigoBarras.setCellValueFactory(data -> data.getValue().codigoBarrasProperty());
        colPreco.setCellValueFactory(data -> new SimpleStringProperty(String.format("%.2f", data.getValue().getPreco())));
        colEstoque.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getEstoque())));
        colMinimo.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getMinimo())));
        tabelaProdutos.setItems(produtos);
        carregarProdutos();
    }

    public void carregarProdutos() {
        produtos.setAll(dao.listar());
    }

    @FXML
    public void salvarProduto() {
        try {
            String nome = nomeField.getText();
            String codigo = codigoBarrasField.getText();
            double preco = Double.parseDouble(precoField.getText().replace(",", "."));
            int estoque = Integer.parseInt(estoqueField.getText());
            int minimo = Integer.parseInt(minimoField.getText());

            Produto produto = new Produto(0, nome, codigo, preco, estoque, minimo);
            dao.salvar(produto);
            carregarProdutos();
            limparCampos();
        } catch (Exception e) {
            alert("Erro ao salvar", "Verifique os campos preenchidos.");
        }
    }

    @FXML
    public void excluirProduto() {
        Produto selecionado = tabelaProdutos.getSelectionModel().getSelectedItem();
        if (selecionado != null) {
            dao.excluir(selecionado.getId());
            carregarProdutos();
        } else {
            alert("Nenhum produto selecionado", "Selecione um produto na tabela.");
        }
    }

    @FXML
    public void limparCampos() {
        nomeField.clear();
        codigoBarrasField.clear();
        precoField.clear();
        estoqueField.clear();
        minimoField.clear();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
