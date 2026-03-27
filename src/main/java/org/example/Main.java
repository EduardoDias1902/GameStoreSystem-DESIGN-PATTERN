package org.example;

import org.example.domain.model.Carrinho;
import org.example.domain.model.Jogo;
import org.example.domain.model.Usuario;
import org.example.domain.repository.CompraRepository;
import org.example.domain.strategy.NotificacaoStrategy;
import org.example.domain.strategy.PagamentoStrategy;
import org.example.infra.factory.NotificacaoFactory;
import org.example.infra.factory.PagamentoFactory;
import org.example.infra.factory.RepositoryFactory;
import org.example.service.CompraService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Usuario usuario = new Usuario("Eduardo");

        List<Jogo> catalogo = List.of(
                new Jogo("Cyber Code", 120),
                new Jogo("Java Legends", 80),
                new Jogo("Bug Souls", 200)
        );

        Carrinho carrinho = new Carrinho();

        while (true) {

            System.out.println("\n1 - Listar jogos");
            System.out.println("2 - Adicionar ao carrinho");
            System.out.println("3 - Ver carrinho");
            System.out.println("4 - Finalizar compra");
            System.out.println("5 - Sair");

            int op = sc.nextInt();

            switch (op) {

                case 1 -> {
                    for (int i = 0; i < catalogo.size(); i++) {
                        Jogo j = catalogo.get(i);
                        System.out.println(i + " - " + j.getNome() + " R$ " + j.getPreco());
                    }
                }

                case 2 -> {
                    int id = sc.nextInt();
                    carrinho.adicionar(catalogo.get(id));
                }

                case 3 -> {
                    for (Jogo j : carrinho.getJogos()) {
                        System.out.println(j.getNome());
                    }
                    System.out.println("Total: R$ " + carrinho.calcularTotal());
                }

                case 4 -> {
                    int tipo = sc.nextInt();

                    PagamentoStrategy pagamento = PagamentoFactory.criar(tipo);
                    NotificacaoStrategy notificacao = NotificacaoFactory.criar();
                    CompraRepository repo = RepositoryFactory.criar();

                    CompraService service =
                            new CompraService(pagamento, notificacao, repo);

                    service.finalizarCompra(usuario, carrinho);
                }

                case 5 -> { return; }
            }
        }
    }
}