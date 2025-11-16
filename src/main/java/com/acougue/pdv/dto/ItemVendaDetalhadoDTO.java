package com.acougue.pdv.dto;

public class ItemVendaDetalhadoDTO {
    private final String dataHora;
    private final String formaPagamento;
    private final String codigoBarras;
    private final String nomeProduto;
    private final int quantidade;
    private final double precoUnitario;
    private final double totalItem;
    private final double totalVenda;

    public ItemVendaDetalhadoDTO(String dataHora, String formaPagamento, String codigoBarras, String nomeProduto,
                                 int quantidade, double precoUnitario, double totalItem, double totalVenda) {
        this.dataHora = dataHora;
        this.formaPagamento = formaPagamento;
        this.codigoBarras = codigoBarras;
        this.nomeProduto = nomeProduto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.totalItem = totalItem;
        this.totalVenda = totalVenda;
    }

    public String getDataHora() { return dataHora; }
    public String getFormaPagamento() { return formaPagamento; }
    public String getCodigoBarras() { return codigoBarras; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public double getTotalItem() { return totalItem; }
    public double getTotalVenda() { return totalVenda; }
}
