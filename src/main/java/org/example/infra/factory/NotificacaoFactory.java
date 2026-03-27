package org.example.infra.factory;

import org.example.domain.strategy.NotificacaoStrategy;
import org.example.infra.notification.EmailNotificacao;

public class NotificacaoFactory {

    public static NotificacaoStrategy criar() {
        return new EmailNotificacao();
    }
}