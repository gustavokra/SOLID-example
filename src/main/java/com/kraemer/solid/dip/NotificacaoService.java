package com.kraemer.solid.dip;

public class NotificacaoService {
    
    private final MensagemService service;

    NotificacaoService(MensagemService service) {
        this.service = service;
    }

    public void notificar(String msg) { 
        service.enviarMensagem(msg);
    }
}
