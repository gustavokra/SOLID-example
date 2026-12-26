package com.kraemer.solid.ocp;

public class DescontoVIP implements Desconto {

    public static final Double valorDesconto = 0.85;

    @Override
    public Double calcularValorComDesconto(Double valor) {
        return valor * valorDesconto;
    }

}
