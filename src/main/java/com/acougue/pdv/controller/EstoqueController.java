package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ProdutoDAO;
import com.acougue.pdv.model.Produto;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class EstoqueController {

    @FXML private TextField codigoField;
    @FXML private TextField ajusteField;
    @FXML private TextField motivoField;
    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, String> colCodigo;
    @FXML private TableColumn<Produto, String> colEstoque;
    @FXML private TableColumn<Produto, String> colMinimo;

    private final ObservableList<Produto> produtos = FXCollections.observableArrayList();
    private final ProdutoDAO dao = new ProdutoDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> data.getValue().nomeProperty());
        colCodigo.setCellValueFactory(data -> data.getValue().codigoBarrasProperty());
        colEstoque.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getEstoque())));
        colMinimo.setCellValueFactory(data -> new SimpleStringProperty(String.valueOf(data.getValue().getMinimo())));
        tabelaProdutos.setItems(produtos);
        carregarProdutos();
    }

    public void carregarProdutos() {
        produtos.setAll(dao.listar());
    }

    @FXML
    public void ajustarEstoque() {
        String codigo = codigoField.getText();
        String ajusteStr = ajusteField.getText();

        try {
            int ajuste = Integer.parseInt(ajusteStr);
            Produto produto = dao.buscarPorCodigo(codigo);

            if (produto == null) {
                alert("Produto não encontrado", "Verifique o código de barras.");
                return;
            }

            int novoEstoque = produto.getEstoque() + ajuste;
            dao.atualizarEstoque(codigo, novoEstoque);
            carregarProdutos();
            limparCampos();
            alert("Estoque atualizado", "Novo estoque: " + novoEstoque);

        } catch (NumberFormatException e) {
            alert("Erro de formato", "O ajuste deve ser um número inteiro.");
        }
    }

    private void limparCampos() {
        codigoField.clear();
        ajusteField.clear();
        motivoField.clear();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
