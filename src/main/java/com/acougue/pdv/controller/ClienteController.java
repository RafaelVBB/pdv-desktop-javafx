package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ClienteDAO;
import com.acougue.pdv.model.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClienteController {

    @FXML private TextField nomeField;
    @FXML private TextField cpfField;
    @FXML private TextField telefoneField;
    @FXML private TextField enderecoField;
    @FXML private TextField limiteField;
    @FXML private TableView<Cliente> tabelaClientes;
    @FXML private TableColumn<Cliente, String> colNome;
    @FXML private TableColumn<Cliente, Double> colFiado;

    private final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private final ClienteDAO dao = new ClienteDAO();

    @FXML
    public void initialize() {
        colNome.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNome()));
        colFiado.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getSaldoFiado()).asObject());
        tabelaClientes.setItems(clientes);
        clientes.setAll(dao.listar());
    }

    @FXML
    public void salvarCliente() {
        try {
            String nome = nomeField.getText();
            String cpf = cpfField.getText();
            String telefone = telefoneField.getText();
            String endereco = enderecoField.getText();
            double limite = Double.parseDouble(limiteField.getText());

            Cliente cliente = new Cliente();
            cliente.setNome(nome);
            cliente.setCpf(cpf);
            cliente.setTelefone(telefone);
            cliente.setEndereco(endereco);
            cliente.setLimiteFiado(limite);
            cliente.setSaldoFiado(0.0);

            dao.salvar(cliente);
            clientes.setAll(dao.listar());

            limparCampos();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText(null);
            alert.setContentText("Erro ao salvar cliente.");
            alert.showAndWait();
        }
    }

    @FXML
    public void limparCampos() {
        nomeField.clear();
        cpfField.clear();
        telefoneField.clear();
        enderecoField.clear();
        limiteField.clear();
    }
}
