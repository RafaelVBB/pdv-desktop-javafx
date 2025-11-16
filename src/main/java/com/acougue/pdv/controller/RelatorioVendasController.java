package com.acougue.pdv.controller;

import com.acougue.pdv.dao.ClienteDAO;
import com.acougue.pdv.dao.VendaDAO;
import com.acougue.pdv.model.Venda;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RelatorioVendasController {

    @FXML private DatePicker dataInicio;
    @FXML private DatePicker dataFim;
    @FXML private TableView<Venda> tabelaVendas;
    @FXML private TableColumn<Venda, String> colData;
    @FXML private TableColumn<Venda, String> colCliente;
    @FXML private TableColumn<Venda, Double> colTotal;
    @FXML private Label totalGeralLabel;

    private final VendaDAO vendaDAO = new VendaDAO();
    private final ClienteDAO clienteDAO = new ClienteDAO();
    @FXML
    public void initialize() {
        colData.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                data.getValue().getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))));

        colCliente.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(
                clienteDAO.buscarNomePorId(data.getValue().getClienteId())));

        colTotal.setCellValueFactory(data -> new javafx.beans.property.SimpleDoubleProperty(data.getValue().getTotal()).asObject());

        // Se quiser período padrão (opcional)
        if (dataInicio != null && dataFim != null) {
            LocalDate hoje = LocalDate.now();
            dataInicio.setValue(hoje);
            dataFim.setValue(hoje);
            gerarRelatorio();
        }
    }

    @FXML
    public void gerarRelatorio() {
        LocalDate inicio = dataInicio.getValue();
        LocalDate fim = dataFim.getValue();

        if (inicio == null || fim == null) {
            alert("Selecione as datas", "Preencha a data inicial e final.");
            return;
        }

        ObservableList<Venda> vendas = FXCollections.observableArrayList(vendaDAO.listarPorPeriodo(inicio, fim));
        tabelaVendas.setItems(vendas);

        double totalGeral = vendas.stream().mapToDouble(Venda::getTotal).sum();
        totalGeralLabel.setText(String.format("Total Geral: R$ %.2f", totalGeral));
    }

    @FXML
    public void exportarParaPDF() {
        List<Venda> vendas = tabelaVendas.getItems();
        if (vendas.isEmpty()) {
            alert("Nada para exportar", "Gere o relatório antes de exportar.");
            return;
        }

        try {
            Document doc = new Document();
            PdfWriter.getInstance(doc, new FileOutputStream("relatorio_vendas.pdf"));
            doc.open();

            doc.add(new Paragraph("Relatório de Vendas"));
            doc.add(new Paragraph("Período: " + dataInicio.getValue() + " até " + dataFim.getValue()));
            doc.add(new Paragraph(" "));

            for (Venda v : vendas) {
                String linha = String.format("Data: %s | Cliente: %s | Total: R$ %.2f",
                        v.getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                        clienteDAO.buscarNomePorId(v.getClienteId()),
                        v.getTotal());
                doc.add(new Paragraph(linha));
            }

            doc.add(new Paragraph(" "));
            doc.add(new Paragraph(totalGeralLabel.getText()));

            doc.close();
            alert("PDF gerado", "Arquivo relatorio_vendas.pdf criado com sucesso.");

        } catch (Exception e) {
            e.printStackTrace();
            alert("Erro", "Não foi possível gerar o PDF.");
        }
    }
    @FXML
    public void exportarParaExcel() {
        List<Venda> vendas = tabelaVendas.getItems();
        if (vendas.isEmpty()) {
            alert("Nada para exportar", "Gere o relatório antes de exportar.");
            return;
        }

        try (org.apache.poi.ss.usermodel.Workbook workbook = new org.apache.poi.xssf.usermodel.XSSFWorkbook()) {
            org.apache.poi.ss.usermodel.Sheet sheet = workbook.createSheet("Relatório de Vendas");

            org.apache.poi.ss.usermodel.Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("Data");
            header.createCell(1).setCellValue("Cliente");
            header.createCell(2).setCellValue("Total (R$)");

            int rowIndex = 1;
            for (Venda v : vendas) {
                org.apache.poi.ss.usermodel.Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(v.getData().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
                row.createCell(1).setCellValue(clienteDAO.buscarNomePorId(v.getClienteId()));
                row.createCell(2).setCellValue(v.getTotal());
            }

            org.apache.poi.ss.usermodel.Row totalRow = sheet.createRow(rowIndex);
            totalRow.createCell(1).setCellValue("Total Geral:");
            totalRow.createCell(2).setCellValue(vendas.stream().mapToDouble(Venda::getTotal).sum());

            try (java.io.FileOutputStream out = new java.io.FileOutputStream("relatorio_vendas.xlsx")) {
                workbook.write(out);
            }

            alert("Excel gerado", "Arquivo relatorio_vendas.xlsx criado com sucesso.");

        } catch (Exception e) {
            e.printStackTrace();
            alert("Erro", "Não foi possível gerar o Excel.");
        }
    }

    private void alert(String titulo, String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }
}
