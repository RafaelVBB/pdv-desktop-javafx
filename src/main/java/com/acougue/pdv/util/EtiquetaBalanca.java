package com.acougue.pdv.util;

public class EtiquetaBalanca {

    private final String codigoBarra;
    private String codigoProduto;
    private double peso;
    private double preco;
    private boolean porPeso = true; // padrão

    public EtiquetaBalanca(String codigoBarra) {
        this.codigoBarra = codigoBarra;
        interpretar();
    }

    private void interpretar() {
        if (codigoBarra == null || codigoBarra.length() != 13 || !codigoBarra.startsWith("2")) {
            return;
        }

        codigoProduto = codigoBarra.substring(1, 6);
        String valorStr = codigoBarra.substring(6, 11);

        if (porPeso) {
            peso = Double.parseDouble(valorStr) / 1000.0;
        } else {
            preco = Double.parseDouble(valorStr) / 100.0;
        }
    }

    public String getCodigoProduto() {
        return codigoProduto;
    }

    public double getPeso() {
        return peso;
    }

    public double getPreco() {
        return preco;
    }

    public boolean isPorPeso() {
        return porPeso;
    }

    public void setPorPeso(boolean porPeso) {
        this.porPeso = porPeso;
    }
}
