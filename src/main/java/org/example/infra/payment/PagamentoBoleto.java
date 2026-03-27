package org.example.infra.payment;

import org.example.domain.strategy.PagamentoStrategy;

public class PagamentoBoleto implements PagamentoStrategy {
    public void pagar(double valor) {
        System.out.println("Pagamento BOLETO: R$ " + valor);
    }
}