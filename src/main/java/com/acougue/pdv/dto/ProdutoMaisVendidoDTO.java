package com.acougue.pdv.dto;

public class ProdutoMaisVendidoDTO {
    private final String codigo;
    private final String nome;
    private final int quantidade;

    public ProdutoMaisVendidoDTO(String codigo, String nome, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.quantidade = quantidade;
    }

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public int getQuantidade() { return quantidade; }
}
