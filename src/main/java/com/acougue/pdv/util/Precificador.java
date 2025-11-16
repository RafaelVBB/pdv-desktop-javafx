package com.acougue.pdv.util;

public class Precificador {
    public static double calcularPrecoFinal(double peso, double custoKg, double margem) {
        double custoTotal = peso * custoKg;
        return custoTotal + (custoTotal * margem / 100);
    }
}
