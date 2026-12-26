package com.kraemer.solid.dip;

public class EmailService implements MensagemService {
    
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando e-mail: " + mensagem);
    }

}
