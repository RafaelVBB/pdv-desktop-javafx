package com.acougue.pdv.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainController {

    public void abrirProdutos() {
        abrirTela("/fxml/produto.fxml", "Cadastro de Produtos");
    }

    public void abrirEstoque() {
        abrirTela("/fxml/estoque.fxml", "Controle de Estoque");
    }

    public void abrirVendas() {
        abrirTela("/fxml/venda.fxml", "PDV - Vendas");
    }

    public void abrirRelatorios() {
        abrirTela("/fxml/relatorios.fxml", "Relatórios");
    }

    public void abrirClientes() {
        abrirTela("/fxml/clientes.fxml", "Cadastro de Clientes");
    }

    public void abrirFiado() {
        abrirTela("/fxml/fiado.fxml", "Controle de Fiado");
    }

    private void abrirTela(String caminhoFxml, String titulo) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(caminhoFxml));
            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.setResizable(true);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
