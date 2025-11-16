package com.acougue.pdv.model;

import java.time.LocalDate;

public class Fiado {

    private int id;
    private int clienteId;
    private String nome;
    private double valor;
    private LocalDate dataVenda;
    private LocalDate vencimento;
    private boolean pago;

    public Fiado(int id, int clienteId, String nome, double valor, LocalDate dataVenda, LocalDate vencimento, boolean pago) {
        this.id = id;
        this.clienteId = clienteId;
        this.nome = nome;
        this.valor = valor;
        this.dataVenda = dataVenda;
        this.vencimento = vencimento;
        this.pago = pago;
    }

    public int getId() { return id; }
    public int getClienteId() { return clienteId; }
    public String getNome() { return nome; }
    public double getValor() { return valor; }
    public LocalDate getDataVenda() { return dataVenda; }
    public LocalDate getVencimento() { return vencimento; }
    public boolean isPago() { return pago; }

    public void setPago(boolean pago) { this.pago = pago; }
}
