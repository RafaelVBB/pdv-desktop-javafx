package com.acougue.pdv.model;

import java.time.LocalDate;

public class ItemCompra {
    private String produto;
    private int quantidade;
    private double preco;
    private double total;
    private LocalDate data;

    public ItemCompra(String produto, int quantidade, double preco, LocalDate data) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.preco = preco;
        this.data = data;
        this.total = quantidade * preco;
    }

    public String getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getData() {
        return data;
    }
}
