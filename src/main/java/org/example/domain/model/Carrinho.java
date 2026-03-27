package org.example.domain.model;

import java.util.*;

public class Carrinho {
    private List<Jogo> jogos = new ArrayList<>();

    public void adicionar(Jogo jogo) { jogos.add(jogo); }
    public List<Jogo> getJogos() { return jogos; }

    public double calcularTotal() {
        return jogos.stream().mapToDouble(Jogo::getPreco).sum();
    }

    public void limpar() { jogos.clear(); }
}