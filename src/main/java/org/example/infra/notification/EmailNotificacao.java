package org.example.infra.notification;

import org.example.domain.strategy.NotificacaoStrategy;

public class EmailNotificacao implements NotificacaoStrategy {
    public void notificar(String usuario, String mensagem) {
        System.out.println("Email para " + usuario + ": " + mensagem);
    }
}