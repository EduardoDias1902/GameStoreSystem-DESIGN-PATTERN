package org.example.infra.repository;

import org.example.domain.repository.CompraRepository;

public class CompraRepositoryImpl implements CompraRepository {
    public void salvar(String usuario, String jogo) {
        System.out.println("Salvando: " + usuario + " comprou " + jogo);
    }
}