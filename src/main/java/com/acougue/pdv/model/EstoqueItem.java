package com.acougue.pdv.model;

import java.time.LocalDate;

public class EstoqueItem {
    private int produtoId;
    private String nomeCorte;
    private double peso;
    private double precoVenda;
    private boolean reaproveitado;
    private LocalDate dataEntrada;

    public EstoqueItem() {
        // Construtor vazio para uso com setters
    }

    public EstoqueItem(int produtoId, double peso) {
        this.produtoId = produtoId;
        this.peso = peso;
    }

    public int getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(int produtoId) {
        this.produtoId = produtoId;
    }

    public String getNomeCorte() {
        return nomeCorte;
    }

    public void setNomeCorte(String nomeCorte) {
        this.nomeCorte = nomeCorte;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public boolean isReaproveitado() {
        return reaproveitado;
    }

    public void setReaproveitado(boolean reaproveitado) {
        this.reaproveitado = reaproveitado;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    // ✅ Método compatível com EstoqueDAO
    public double getQuantidade() {
        return this.peso;
    }
}
