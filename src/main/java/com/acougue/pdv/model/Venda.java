package com.acougue.pdv.model;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venda {
    private int id;
    private int clienteId; // pode ser 0 se não houver cliente
    private LocalDateTime data; // compatível com getData()
    private String formaPagamento;
    private double total;

    // Properties para HistoricoController
    private final SimpleStringProperty dataFormatada = new SimpleStringProperty();
    private final SimpleDoubleProperty totalProp = new SimpleDoubleProperty();
    private final SimpleStringProperty resumoItens = new SimpleStringProperty("");

    public Venda(int id, LocalDateTime data, String formaPagamento, double total) {
        this.id = id;
        this.data = data;
        this.formaPagamento = formaPagamento;
        this.total = total;

        // Default clienteId
        this.clienteId = 0;

        atualizarProperties();
    }

    // Construtor completo se você usa cliente
    public Venda(int id, int clienteId, LocalDateTime data, String formaPagamento, double total) {
        this.id = id;
        this.clienteId = clienteId;
        this.data = data;
        this.formaPagamento = formaPagamento;
        this.total = total;
        atualizarProperties();
    }

    private void atualizarProperties() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        this.dataFormatada.set(data != null ? data.format(fmt) : "");
        this.totalProp.set(total);
        if (resumoItens.get() == null) resumoItens.set("");
    }

    public int getId() { return id; }
    public int getClienteId() { return clienteId; }
    public LocalDateTime getData() { return data; }
    public String getFormaPagamento() { return formaPagamento; }
    public double getTotal() { return total; }

    public void setResumoItens(String resumo) { this.resumoItens.set(resumo); }
    public SimpleStringProperty dataFormatadaProperty() { return dataFormatada; }
    public SimpleDoubleProperty totalProperty() { return totalProp; }
    public SimpleStringProperty resumoItensProperty() { return resumoItens; }
}
