package com.kraemer.solid.ocp;

public class DescontoComum implements Desconto {

    public static final Double valorDesconto = 0.95;

    @Override
    public Double calcularValorComDesconto(Double valor) {
        return valor * valorDesconto;
    }

}
