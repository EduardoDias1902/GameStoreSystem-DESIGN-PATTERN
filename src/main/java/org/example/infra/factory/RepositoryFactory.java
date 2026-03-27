package org.example.infra.factory;

import org.example.domain.repository.CompraRepository;
import org.example.infra.repository.CompraRepositoryImpl;

public class RepositoryFactory {

    public static CompraRepository criar() {
        return new CompraRepositoryImpl();
    }
}