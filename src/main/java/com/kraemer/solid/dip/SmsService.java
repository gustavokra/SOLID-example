package com.kraemer.solid.dip;

public class SmsService implements MensagemService {
    
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}
