package com.kraemer.solid.dpi;

public class SmsService implements MensagemService {
    
    @Override
    public void enviarMensagem(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}
