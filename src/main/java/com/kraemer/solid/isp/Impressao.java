package com.kraemer.solid.isp;

public class Impressao {
    
    public void printarTiposImpressoras() {
        var impressoraSimples = new ImpressoraSimples();

        impressoraSimples.imprimir();

        var impressoraMultifuncional = new ImpressoraMultifuncional();

        impressoraMultifuncional.imprimir();
        impressoraMultifuncional.digitalizar();
    }

}
