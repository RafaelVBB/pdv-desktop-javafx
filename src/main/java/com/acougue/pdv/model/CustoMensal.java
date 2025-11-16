package com.acougue.pdv.model;

public class CustoMensal {
    private String descricao;
    private double valor;
    private String data;

    public CustoMensal(String descricao, double valor, String data) {
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
    }

    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public String getData() { return data; }
}
