package com.acougue.pdv.controller;

import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.dto.FaturamentoDiaDTO;
import com.acougue.pdv.dto.ProdutoMaisVendidoDTO;
import javafx.fxml.FXML;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;

import java.util.List;

public class PainelController {

    @FXML private LineChart<String, Number> graficoFaturamento;
    @FXML private BarChart<String, Number> graficoProdutos;
    @FXML private PieChart graficoFiado;

    private final VendaDAO vendaDAO = new VendaDAO();

    @FXML
    public void initialize() {
        carregarFaturamento();
        carregarProdutosMaisVendidos();
    }

    private void carregarFaturamento() {
        List<FaturamentoDiaDTO> dados = vendaDAO.faturamentoPorDia();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        for (FaturamentoDiaDTO f : dados) {
            serie.getData().add(new XYChart.Data<>(f.getDia(), f.getTotal()));
        }

        graficoFaturamento.getData().clear();
        graficoFaturamento.getData().add(serie);
    }

    private void carregarProdutosMaisVendidos() {
        List<ProdutoMaisVendidoDTO> dados = vendaDAO.produtosMaisVendidos();
        XYChart.Series<String, Number> serie = new XYChart.Series<>();

        for (ProdutoMaisVendidoDTO p : dados) {
            serie.getData().add(new XYChart.Data<>(p.getNome(), p.getQuantidade()));
        }

        graficoProdutos.getData().clear();
        graficoProdutos.getData().add(serie);
    }
}
