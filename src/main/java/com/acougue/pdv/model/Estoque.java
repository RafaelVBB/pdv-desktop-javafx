package com.acougue.pdv.model;

import javafx.beans.property.*;

public class Estoque {
    private final IntegerProperty produtoId = new SimpleIntegerProperty();
    private final StringProperty nome = new SimpleStringProperty();
    private final DoubleProperty quantidade = new SimpleDoubleProperty();

    public Estoque(int produtoId, String nome, double quantidade) {
        this.produtoId.set(produtoId);
        this.nome.set(nome);
        this.quantidade.set(quantidade);
    }

    public int getProdutoId() { return produtoId.get(); }
    public String getNome() { return nome.get(); }
    public double getQuantidade() { return quantidade.get(); }

    public IntegerProperty produtoIdProperty() { return produtoId; }
    public StringProperty nomeProperty() { return nome; }
    public DoubleProperty quantidadeProperty() { return quantidade; }
}
