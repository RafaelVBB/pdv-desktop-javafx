package com.acougue.pdv.model;

import java.time.LocalDate;

public class ContaFinanceira {

    private int id;
    private String tipo; // "Receber" ou "Pagar"
    private String nome; // Cliente ou Fornecedor
    private double valor;
    private LocalDate vencimento;
    private boolean pago;

    public ContaFinanceira(int id, String tipo, String nome, double valor, LocalDate vencimento, boolean pago) {
        this.id = id;
        this.tipo = tipo;
        this.nome = nome;
        this.valor = valor;
        this.vencimento = vencimento;
        this.pago = pago;
    }

    public int getId() { return id; }
    public String getTipo() { return tipo; }
    public String getNome() { return nome; }
    public double getValor() { return valor; }
    public LocalDate getVencimento() { return vencimento; }
    public boolean isPago() { return pago; }

    public void setPago(boolean pago) { this.pago = pago; }
}
