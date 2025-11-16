package com.acougue.pdv.model;

public class ItemVenda {
    private String codigoBarras;
    private String nomeProduto;
    private int quantidade;
    private double precoUnitario;
    private double total;

    public ItemVenda(String codigoBarras, String nomeProduto, int quantidade, double precoUnitario) {
        this.codigoBarras = codigoBarras;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        recalcularTotal();
    }

    public String getCodigoBarras() { return codigoBarras; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public double getTotal() { return total; }

    public void setQuantidade(int quantidade) { this.quantidade = quantidade; recalcularTotal(); }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; recalcularTotal(); }

    public void recalcularTotal() { this.total = quantidade * precoUnitario; }
}
