package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ClienteDAO;
import com.acougue.pdv.model.Cliente;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PagamentoController {

    @FXML private ComboBox<Cliente> clienteBox;
    @FXML private Label saldoLabel;
    @FXML private TextField valorField;

    private Cliente clienteSelecionado;
    private final ClienteDAO dao = new ClienteDAO();

    @FXML
    public void initialize() {
        clienteBox.setItems(FXCollections.observableArrayList(dao.listar()));
        clienteBox.setOnAction(e -> {
            clienteSelecionado = clienteBox.getSelectionModel().getSelectedItem();
            if (clienteSelecionado != null) {
                saldoLabel.setText(String.format("Fiado Atual: R$ %.2f", clienteSelecionado.getSaldoFiado()));
            }
        });
    }

    @FXML
    public void registrarPagamento() {
        try {
            double valor = Double.parseDouble(valorField.getText());
            double novoSaldo = clienteSelecionado.getSaldoFiado() - valor;
            if (novoSaldo < 0) novoSaldo = 0;

            dao.atualizarSaldoFiado(clienteSelecionado.getId(), novoSaldo);
            saldoLabel.setText(String.format("Fiado Atual: R$ %.2f", novoSaldo));
            valorField.clear();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Pagamento");
            alert.setHeaderText(null);
            alert.setContentText("Pagamento registrado com sucesso!");
            alert.showAndWait();

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Erro");
            alert.setHeaderText(null);
            alert.setContentText("Erro ao registrar pagamento.");
            alert.showAndWait();
        }
    }
}
