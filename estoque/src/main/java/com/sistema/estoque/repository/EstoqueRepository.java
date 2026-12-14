package com.sistema.estoque.repository;

import com.sistema.estoque.model.Estoque;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EstoqueRepository extends JpaRepository<Estoque, UUID> {
    Estoque findByProdutoEqualsIgnoreCase(String produto);
}
