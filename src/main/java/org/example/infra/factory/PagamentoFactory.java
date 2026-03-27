package org.example.infra.factory;

import org.example.domain.strategy.PagamentoStrategy;
import org.example.infra.payment.PagamentoBoleto;
import org.example.infra.payment.PagamentoCartao;
import org.example.infra.payment.PagamentoPix;

public class PagamentoFactory {

    public static PagamentoStrategy criar(int tipo) {
        return (PagamentoStrategy) switch (tipo) {
            case 1 -> new PagamentoCartao();
            case 2 -> new PagamentoPix();
            case 3 -> new PagamentoBoleto();
            default -> throw new IllegalArgumentException("Tipo inválido");
        };
    }
}