package com.kraemer.solid.ocp;

public class CalculadoraDesconto {
    
    public Double calcular(Desconto desconto, Double valor) {
        return desconto.calcularValorComDesconto(valor);
    }

}