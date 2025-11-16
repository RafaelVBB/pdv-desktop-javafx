package com.acougue.pdv.controller;

import com.acougue.pdv.dao.CompraDAO;
import com.acougue.pdv.dao.ProdutoDAO;
import com.acougue.pdv.model.Compra;
import com.acougue.pdv.model.Produto;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class CompraController {

    @FXML private TextField codigoProdutoField;
    @FXML private TextField quantidadeField;
    @FXML private TextField valorUnitarioField;
    @FXML private DatePicker dataPicker;
    @FXML private ComboBox<String> fornecedorCombo;

    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final CompraDAO compraDAO = new CompraDAO();

    @FXML
    public void initialize() {
        dataPicker.setValue(LocalDate.now());
        // Simulação de fornecedores (substituir por DAO real se necessário)
        fornecedorCombo.getItems().addAll("1 - Frigorífico Sul", "2 - Agropecuária Norte");
    }

    @FXML
    public void salvarCompra() {
        try {
            String codigo = codigoProdutoField.getText();
            int quantidade = Integer.parseInt(quantidadeField.getText());
            double valor = Double.parseDouble(valorUnitarioField.getText().replace(",", "."));
            LocalDate data = dataPicker.getValue();
            int fornecedorId = Integer.parseInt(fornecedorCombo.getValue().split(" ")[0]);

            Produto produto = produtoDAO.buscarPorCodigo(codigo);
            if (produto == null) {
                alert("Produto não encontrado", "Verifique o código de barras informado.");
                return;
            }

            Compra compra = new Compra(0, fornecedorId, codigo, quantidade, valor, data);
            compraDAO.salvar(compra);
            alert("Compra registrada", "Estoque atualizado com sucesso.");
            limparCampos();

        } catch (Exception e) {
            alert("Erro ao salvar", "Verifique os dados preenchidos.");
        }
    }

    private void limparCampos() {
        codigoProdutoField.clear();
        quantidadeField.clear();
        valorUnitarioField.clear();
        dataPicker.setValue(LocalDate.now());
        fornecedorCombo.getSelectionModel().clearSelection();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
