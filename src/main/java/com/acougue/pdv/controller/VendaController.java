package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ProdutoDAO;
import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.model.ItemVenda;
import com.acougue.pdv.model.Produto;
import com.acougue.pdv.model.Venda;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class VendaController {

    @FXML private TextField codigoField;
    @FXML private TextField quantidadeField;
    @FXML private TableView<ItemVenda> tabelaItens;
    @FXML private TableColumn<ItemVenda, String> colCodigo;
    @FXML private TableColumn<ItemVenda, String> colNome;
    @FXML private TableColumn<ItemVenda, Number> colQuantidade;
    @FXML private TableColumn<ItemVenda, Number> colPreco;
    @FXML private TableColumn<ItemVenda, Number> colTotal;
    @FXML private Label totalLabel;
    @FXML private ChoiceBox<String> formaPagamentoChoice;

    private final ObservableList<ItemVenda> itens = FXCollections.observableArrayList();
    private final ProdutoDAO produtoDAO = new ProdutoDAO();
    private final VendaDAO vendaDAO = new VendaDAO();

    @FXML
    public void initialize() {
        tabelaItens.setItems(itens);
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigoBarras()));
        colNome.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNomeProduto()));
        colQuantidade.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getQuantidade()));
        colPreco.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getPrecoUnitario()));
        colTotal.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getTotal()));

        formaPagamentoChoice.setItems(FXCollections.observableArrayList("Dinheiro", "Cartão Débito", "Cartão Crédito", "PIX", "Fiado"));
        formaPagamentoChoice.setValue("Dinheiro");

        atualizarTotal();
        quantidadeField.setText("1");

        codigoField.setOnAction(e -> adicionarItem());

        tabelaItens.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case DELETE -> cancelarItem();
                case F5 -> finalizarVenda();
                default -> {}
            }
        });
    }

    @FXML
    public void adicionarItem() {
        String codigo = codigoField.getText() != null ? codigoField.getText().trim() : "";
        if (codigo.isEmpty()) {
            alert("Código vazio", "Informe ou escaneie o código de barras.");
            return;
        }

        int qtd;
        try {
            qtd = Integer.parseInt(quantidadeField.getText().trim());
            if (qtd <= 0) throw new NumberFormatException();
        } catch (NumberFormatException ex) {
            alert("Quantidade inválida", "Informe um número inteiro maior que zero.");
            return;
        }

        Produto produto = produtoDAO.buscarPorCodigo(codigo);
        if (produto == null) {
            alert("Produto não encontrado", "Verifique o código de barras informado.");
            return;
        }

        ItemVenda existente = itens.stream()
                .filter(iv -> iv.getCodigoBarras().equals(codigo))
                .findFirst()
                .orElse(null);

        if (existente != null) {
            existente.setQuantidade(existente.getQuantidade() + qtd);
            existente.recalcularTotal();
            tabelaItens.refresh();
        } else {
            ItemVenda novo = new ItemVenda(
                    produto.getCodigoBarras(),
                    produto.getNome(),
                    qtd,
                    produto.getPreco()
            );
            itens.add(novo);
        }

        atualizarTotal();
        limparCamposEntrada();
    }

    @FXML
    public void cancelarItem() {
        ItemVenda selecionado = tabelaItens.getSelectionModel().getSelectedItem();
        if (selecionado == null) {
            alert("Nenhum item selecionado", "Selecione um item na tabela para cancelar.");
            return;
        }
        itens.remove(selecionado);
        atualizarTotal();
    }

    @FXML
    public void cancelarVenda() {
        if (itens.isEmpty()) {
            alert("Venda vazia", "Não há itens para cancelar.");
            return;
        }
        itens.clear();
        atualizarTotal();
        alert("Venda cancelada", "Todos os itens foram removidos.");
    }

    @FXML
    public void finalizarVenda() {
        if (itens.isEmpty()) {
            alert("Sem itens", "Adicione itens antes de finalizar a venda.");
            return;
        }

        String formaPagamento = formaPagamentoChoice.getValue();
        double total = itens.stream().mapToDouble(ItemVenda::getTotal).sum();

        Venda venda = new Venda(0, LocalDateTime.now(), formaPagamento, total);
        boolean sucesso = vendaDAO.salvarVendaComItens(venda, new ArrayList<>(itens));

        if (!sucesso) {
            alert("Erro ao salvar", "Não foi possível salvar a venda. Verifique estoque e tente novamente.");
            return;
        }

        alert("Venda concluída", String.format("Total: R$ %.2f\nForma de pagamento: %s", total, formaPagamento));
        itens.clear();
        atualizarTotal();
    }

    private void atualizarTotal() {
        double total = itens.stream().mapToDouble(ItemVenda::getTotal).sum();
        totalLabel.setText(String.format("R$ %.2f", total));
    }

    private void limparCamposEntrada() {
        codigoField.clear();
        quantidadeField.setText("1");
        codigoField.requestFocus();
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
