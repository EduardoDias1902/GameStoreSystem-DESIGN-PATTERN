package org.example.Caos;
import java.util.*;

public class GameStoreSystem {
    static Scanner sc = new Scanner(System.in);

    static List<String> jogos = Arrays.asList("Dark souls 3","The Witcher 3","Red Dead Redemption 2","Helldivers 2","Ghost of Tsushima","God of War Ragnarök");
    static List<Double> precos = Arrays.asList(211.52,39.99,74.94,199.90,249.90,249.90);
    static List<String> carrinho = new ArrayList<>();
    static List<String> compras = new ArrayList<>();
    public static void main(String[] args) {

        System.out.println("=== GAMESTORE (VERSÃO CAÓTICA) ===");

        while (true) {
            System.out.println("\n1 - Listar jogos");
            System.out.println("2 - Adicionar ao carrinho");
            System.out.println("3 - Ver carrinho");
            System.out.println("4 - Finalizar compra");
            System.out.println("5 - Sair");

            int op = sc.nextInt();

            if (op == 1) {
                listarJogos();

            } else if (op == 2) {
                adicionarCarrinho();

            } else if (op == 3) {
                verCarrinho();

            } else if (op == 4) {
                finalizarCompra();

            } else {
                break;
            }
        }
    }

    // 🔹 Mistura de apresentação + regra + dados
    public static void listarJogos() {
        for (int i = 0; i < jogos.size(); i++) {
            System.out.println(i + " - " + jogos.get(i) + " R$" + precos.get(i));
        }
    }

    // 🔹 Acesso direto a dados globais
    public static void adicionarCarrinho() {
        System.out.println("Escolha o jogo:");
        int id = sc.nextInt();

        carrinho.add(jogos.get(id));

        System.out.println("Jogo adicionado!");
    }

    public static void verCarrinho() {
        double total = 0;

        for (String jogo : carrinho) {
            int index = jogos.indexOf(jogo);
            total += precos.get(index);
        }

        System.out.println("Carrinho: " + carrinho);
        System.out.println("Total: R$" + total);
    }

    public static void finalizarCompra() {

        if (carrinho.isEmpty()) {
            System.out.println("Carrinho vazio!");
            return;
        }

        double total = 0;

        for (String jogo : carrinho) {
            int index = jogos.indexOf(jogo);
            total += precos.get(index);
        }

        System.out.println("Forma de pagamento: 1-Cartão 2-PIX 3-Boleto");
        int pag = sc.nextInt();

        if (pag == 1) {
            System.out.println("Processando CARTÃO...");
        } else if (pag == 2) {
            System.out.println("Processando PIX...");
        } else if (pag == 3) {
            System.out.println("Gerando BOLETO...");
        } else {
            System.out.println("Pagamento inválido");
            return;
        }

        for (String jogo : carrinho) {
            compras.add(jogo);
        }

        System.out.println("Email enviado: Compra de " + carrinho);

        System.out.println("Dê uma nota de 1 a 5:");
        int nota = sc.nextInt();
        System.out.println("Avaliação registrada: " + nota);


        carrinho.clear();

        System.out.println("Compra finalizada!");
    }
}

