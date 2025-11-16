package com.acougue.pdv.model;

import java.time.LocalDate;

public class Desossa {
    private int id;
    private String tipoEntrada;
    private double pesoEntrada;
    private double custoTotal;
    private LocalDate data;

    // Getters e setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public double getPesoEntrada() {
        return pesoEntrada;
    }

    public void setPesoEntrada(double pesoEntrada) {
        this.pesoEntrada = pesoEntrada;
    }

    public double getCustoTotal() {
        return custoTotal;
    }

    public void setCustoTotal(double custoTotal) {
        this.custoTotal = custoTotal;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }
}
