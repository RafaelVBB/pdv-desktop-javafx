package com.acougue.pdv.model;

public class Cliente {

    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String endereco;
    private double limiteFiado;
    private double saldoFiado;

    public Cliente() {}

    public Cliente(int id, String nome, String cpf, String telefone, String endereco, double limiteFiado, double saldoFiado) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.endereco = endereco;
        this.limiteFiado = limiteFiado;
        this.saldoFiado = saldoFiado;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public double getLimiteFiado() { return limiteFiado; }
    public void setLimiteFiado(double limiteFiado) { this.limiteFiado = limiteFiado; }

    public double getSaldoFiado() { return saldoFiado; }
    public void setSaldoFiado(double saldoFiado) { this.saldoFiado = saldoFiado; }
}
