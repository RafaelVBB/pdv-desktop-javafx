package com.acougue.pdv.dto;

public class FaturamentoDiaDTO {
    private final String dia;
    private final double total;

    public FaturamentoDiaDTO(String dia, double total) {
        this.dia = dia;
        this.total = total;
    }

    public String getDia() { return dia; }
    public double getTotal() { return total; }
}
