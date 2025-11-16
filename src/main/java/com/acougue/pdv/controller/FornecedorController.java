package com.acougue.pdv.controller;

import com.acougue.pdv.dao.FornecedorDAO;
import com.acougue.pdv.model.Fornecedor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class FornecedorController {

    @FXML private TextField nomeField;
    @FXML private TextField cnpjField;
    @FXML private TextField telefoneField;
    @FXML private TextField enderecoField;
    @FXML private TableView<Fornecedor> tabelaFornecedores;
    @FXML private TableColumn<Fornecedor, String> colNome;
    @FXML private TableColumn<Fornecedor, String> colCnpj;
    @FXML private TableColumn<Fornecedor, String> colTelefone;
    @FXML private TableColumn<Fornecedor, String> colEndereco;

    private final ObservableList<Fornecedor> fornecedores = FXCollections.observableArrayList();
    private final FornecedorDAO dao = new FornecedorDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colCnpj.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getCnpj()));
        colTelefone.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTelefone()));
        colEndereco.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEndereco()));
        tabelaFornecedores.setItems(fornecedores);
        carregarFornecedores();
    }

    public void carregarFornecedores() {
        fornecedores.setAll(dao.listar());
    }

    @FXML
    public void salvarFornecedor() {
        String nome = nomeField.getText();
        String cnpj = cnpjField.getText();
        String telefone = telefoneField.getText();
        String endereco = enderecoField.getText();

        if (nome.isEmpty() || cnpj.isEmpty()) {
            alert("Campos obrigatórios", "Preencha o nome e o CNPJ.");
            return;
        }

        Fornecedor fornecedor = new Fornecedor(0, nome, cnpj, telefone, endereco);
        dao.salvar(fornecedor);
        carregarFornecedores();
        limparCampos();
    }

    @FXML
    public void limparCampos() {
        nomeField.clear();
        cnpjField.clear();
        telefoneField.clear();
        enderecoField.clear();
    }

    @FXML
    public void excluirFornecedor() {
        Fornecedor selecionado = tabelaFornecedores.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            alert("Nenhum selecionado", "Selecione um fornecedor para excluir.");
            return;
        }

        dao.excluir(selecionado.getId());
        carregarFornecedores();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
