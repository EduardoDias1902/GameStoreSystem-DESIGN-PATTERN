package org.example.infra.payment;

import domain.strategy.PagamentoStrategy;

public class PagamentoCartao implements PagamentoStrategy {
    public void pagar(double valor) {
        System.out.println("Pagamento CARTÃO: R$ " + valor);
    }
}