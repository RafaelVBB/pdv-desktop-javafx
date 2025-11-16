package com.acougue.pdv.model;

public class CorteCarne {
    private int id;
    private String nome;
    private double peso;
    private double custoKg;
    private double margem;
    private double precoFinal;
    private boolean reaproveitado;

    // Getters e setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getCustoKg() {
        return custoKg;
    }

    public void setCustoKg(double custoKg) {
        this.custoKg = custoKg;
    }

    public double getMargem() {
        return margem;
    }

    public void setMargem(double margem) {
        this.margem = margem;
    }

    public double getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public boolean isReaproveitado() {
        return reaproveitado;
    }

    public void setReaproveitado(boolean reaproveitado) {
        this.reaproveitado = reaproveitado;
    }
}
