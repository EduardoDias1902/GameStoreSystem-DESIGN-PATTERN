package org.example.infra.payment;

import domain.strategy.PagamentoStrategy;

public class PagamentoPix implements PagamentoStrategy {
    public void pagar(double valor) {
        System.out.println("Pagamento PIX: R$ " + valor);
    }
}