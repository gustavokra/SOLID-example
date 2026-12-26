package com.kraemer.solid.isp;

public class ImpressoraMultifuncional implements Impressora, Digitalizadora {

    @Override
    public void digitalizar() {
        System.out.println("Digitalizando ...");
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimindo ...");
    }
    
}
