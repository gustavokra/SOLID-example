package com.kraemer.solid.dip;

public class NotificacaoMensagem {
    public void enviarMensagem() {
        var email = new EmailService();
        var notificacaoEmail = new NotificacaoService(email);

        notificacaoEmail.notificar("Olá!");

        var sms = new SmsService();
        var notificacaoSms = new NotificacaoService(sms);

        notificacaoSms.notificar("Olá!");
    }
}
