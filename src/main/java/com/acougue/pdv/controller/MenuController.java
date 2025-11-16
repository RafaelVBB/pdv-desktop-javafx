package com.acougue.pdv.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;

public class MenuController {

    @FXML
    public void abrirTela(String caminhoFXML, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFXML));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(titulo);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

            // ✅ Força o layout após a janela estar visível
            root.requestLayout();
            scene.getWindow().sizeToScene();

        } catch (IOException e) {
            System.out.println("Erro ao abrir tela: " + caminhoFXML);
            e.printStackTrace();
        }
    }

    @FXML public void abrirDashboardFinanceiro() { abrirTela("/fxml/dashboard.fxml", "Dashboard Financeiro"); }
    @FXML public void abrirCliente() { abrirTela("/fxml/cliente.fxml", "Cadastro de Clientes"); }
    @FXML public void abrirCompra() { abrirTela("/fxml/compra.fxml", "Registro de Compras"); }
    @FXML public void abrirDashboard() { abrirTela("/fxml/dashboard.fxml", "Dashboard"); }
    @FXML public void abrirFornecedor() { abrirTela("/fxml/fornecedor.fxml", "Cadastro de Fornecedores"); }
    @FXML public void abrirPagamento() { abrirTela("/fxml/pagamento.fxml", "Pagamento de Fiado"); }
    @FXML public void abrirFiado() { abrirTela("/fxml/fiado.fxml", "Fiado"); }
    @FXML public void abrirBalanca() { abrirTela("/fxml/balanca.fxml", "Integração com Balança"); }
    @FXML public void abrirEstoque() { abrirTela("/fxml/estoque.fxml", "Controle de Estoque"); }
    @FXML public void abrirVenda() { abrirTela("/fxml/venda.fxml", "Nova Venda"); }
    @FXML public void abrirHistorico() { abrirTela("/fxml/historico.fxml", "Histórico de Vendas"); }
    @FXML public void abrirCadastroProdutos() { abrirTela("/fxml/produto.fxml", "Cadastro de Produtos"); }
    @FXML public void abrirCortesCarne() { abrirTela("/fxml/corte_carne.fxml", "Produtos - Cortes de Carne"); }
    @FXML public void abrirCustoOperacional() { abrirTela("/fxml/custo.fxml", "Custo Operacional"); }
    @FXML public void abrirTelaDesossa() { abrirTela("/fxml/desossa.fxml", "Lançamento de Desossa"); }
    @FXML public void abrirPainel() { abrirTela("/fxml/painel.fxml", "Painel de Gestão"); }

    @FXML public void abrirRelatorioCompras() { abrirTela("/fxml/relatorio_compras.fxml", "Relatório de Compras"); }
    @FXML public void abrirRelatorioFiado() { abrirTela("/fxml/relatorio_fiado.fxml", "Relatório de Fiado"); }
    @FXML public void abrirRelatorioVendas() { abrirTela("/fxml/relatorio_vendas.fxml", "Relatório de Vendas"); }
    @FXML public void abrirRelatorioProdutos() { abrirTela("/fxml/relatorio_produtos.fxml", "Relatório por Produto"); }
    @FXML public void abrirFinanceiro() { abrirTela("/fxml/financeiro.fxml", "Financeiro"); }

    @FXML public void sair() {
        Window window = Stage.getWindows().stream()
                .filter(Window::isShowing)
                .findFirst()
                .orElse(null);

        if (window instanceof Stage) {
            ((Stage) window).close();
        }
    }
}
