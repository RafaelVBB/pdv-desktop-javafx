package com.acougue.pdv.model;

import java.time.LocalDate;

public class Compra {
    private int id;
    private int fornecedorId;
    private String produtoCodigo;
    private int quantidade;
    private double valorUnitario;
    private LocalDate data;

    public Compra(int id, int fornecedorId, String produtoCodigo, int quantidade, double valorUnitario, LocalDate data) {
        this.id = id;
        this.fornecedorId = fornecedorId;
        this.produtoCodigo = produtoCodigo;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.data = data;
    }

    public int getId() { return id; }
    public int getFornecedorId() { return fornecedorId; }
    public String getProdutoCodigo() { return produtoCodigo; }
    public int getQuantidade() { return quantidade; }
    public double getValorUnitario() { return valorUnitario; }
    public LocalDate getData() { return data; }
}
