package com.acougue.pdv.model;

import javafx.beans.property.*;

public class Produto {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty nome = new SimpleStringProperty();
    private final StringProperty codigoBarras = new SimpleStringProperty();
    private final DoubleProperty preco = new SimpleDoubleProperty();
    private final IntegerProperty estoque = new SimpleIntegerProperty();
    private final IntegerProperty minimo = new SimpleIntegerProperty();

    public Produto(int id, String nome, String codigoBarras, double preco, int estoque, int minimo) {
        this.id.set(id);
        this.nome.set(nome);
        this.codigoBarras.set(codigoBarras);
        this.preco.set(preco);
        this.estoque.set(estoque);
        this.minimo.set(minimo);
    }

    public int getId() {
        return id.get();
    }

    public String getNome() {
        return nome.get();
    }

    public String getCodigoBarras() {
        return codigoBarras.get();
    }

    public double getPreco() {
        return preco.get();
    }

    public int getEstoque() {
        return estoque.get();
    }

    public int getMinimo() {
        return minimo.get();
    }

    public IntegerProperty idProperty() {
        return id;
    }

    public StringProperty nomeProperty() {
        return nome;
    }

    public StringProperty codigoBarrasProperty() {
        return codigoBarras;
    }

    public DoubleProperty precoProperty() {
        return preco;
    }

    public IntegerProperty estoqueProperty() {
        return estoque;
    }

    public IntegerProperty minimoProperty() {
        return minimo;
    }
}
