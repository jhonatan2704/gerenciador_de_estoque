package com.sistema.produtos.repository;

import com.sistema.produtos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<Produto, UUID> {
    Produto findByProdutoEqualsIgnoreCase(String nome);
}
