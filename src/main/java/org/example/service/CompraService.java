package org.example.service;

import org.example.domain.model.Carrinho;
import org.example.domain.model.Jogo;
import org.example.domain.model.Usuario;
import org.example.domain.repository.CompraRepository;
import org.example.domain.strategy.NotificacaoStrategy;
import org.example.domain.strategy.PagamentoStrategy;

public class CompraService {

    private PagamentoStrategy pagamento;
    private NotificacaoStrategy notificacao;
    private CompraRepository repository;

    public CompraService(PagamentoStrategy pagamento,
                         NotificacaoStrategy notificacao,
                         CompraRepository repository) {
        this.pagamento = pagamento;
        this.notificacao = notificacao;
        this.repository = repository;
    }

    public void finalizarCompra(Usuario usuario, Carrinho carrinho) {

        if (carrinho.getJogos().isEmpty()) {
            System.out.println("Carrinho vazio!");
            return;
        }

        double total = carrinho.calcularTotal();

        pagamento.pagar(total);

        for (Jogo jogo : carrinho.getJogos()) {
            repository.salvar(usuario.getNome(), jogo.getNome());
        }

        notificacao.notificar(usuario.getNome(), "Compra realizada com sucesso!");

        carrinho.limpar();
    }
}