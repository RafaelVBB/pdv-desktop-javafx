package com.acougue.pdv.controller;

import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.dto.FaturamentoDiaDTO;
import com.acougue.pdv.dto.ProdutoMaisVendidoDTO;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.util.List;

public class DashboardController {

    @FXML private Label totalFaturamentoLabel;
    @FXML private BarChart<String, Number> graficoVendas;
    @FXML private PieChart graficoRecebimentos;
    @FXML private BarChart<String, Number> graficoProdutos;

    private final VendaDAO vendaDAO = new VendaDAO();

    @FXML
    public void initialize() {
        carregarGraficoVendas();
        carregarGraficoProdutosMaisVendidos();
    }

    private void carregarGraficoVendas() {
        List<FaturamentoDiaDTO> faturamento = vendaDAO.faturamentoPorDia();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();
        double total = 0;

        for (FaturamentoDiaDTO f : faturamento) {
            serie.getData().add(new XYChart.Data<>(f.getDia(), f.getTotal()));
            total += f.getTotal();
        }

        graficoVendas.getData().clear();
        graficoVendas.getData().add(serie);
        totalFaturamentoLabel.setText(String.format("Faturamento Total: R$ %.2f", total));
    }

    private void carregarGraficoProdutosMaisVendidos() {
        List<ProdutoMaisVendidoDTO> produtos = vendaDAO.produtosMaisVendidos();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        for (ProdutoMaisVendidoDTO p : produtos) {
            serie.getData().add(new XYChart.Data<>(p.getNome(), p.getQuantidade()));
        }

        graficoProdutos.getData().clear();
        graficoProdutos.getData().add(serie);
    }
}
