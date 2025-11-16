package com.acougue.pdv.model;

public class DesossaItem {
    private int id;
    private int desossaId;
    private String nomeCorte;
    private double peso;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDesossaId() {
        return desossaId;
    }

    public void setDesossaId(int desossaId) {
        this.desossaId = desossaId;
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
}
