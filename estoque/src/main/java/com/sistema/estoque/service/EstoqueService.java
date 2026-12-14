package com.sistema.estoque.service;

import com.sistema.estoque.dto.EstoqueDto;
import com.sistema.estoque.model.Estoque;
import com.sistema.estoque.repository.EstoqueRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
public class EstoqueService {
    private final EstoqueRepository estoqueRepository;
    public EstoqueService(EstoqueRepository estoqueRepository) {
        this.estoqueRepository = estoqueRepository;
    }


    public List<Estoque> findAll(){
        return estoqueRepository.findAll();
    }

    public Estoque adicionar(EstoqueDto estoquedto){
        Estoque estoque = new Estoque();
        estoque.setProduto(estoquedto.getProduto());
        estoque.setQuantidade(estoquedto.getQuantidade());
        estoqueRepository.save(estoque);
        return estoque;
    }

    public Estoque retirada(EstoqueDto estoque) {
        Estoque estoqueExistente = estoqueRepository.findByProdutoEqualsIgnoreCase(estoque.getProduto());
        if(estoqueExistente == null){
            throw new RuntimeException("Estoque não disponivel!");
        }

        int novaQuantidade = estoqueExistente.getQuantidade() - estoque.getQuantidade();
        if(novaQuantidade < 0){
            throw new IllegalArgumentException("Quantidade disponivel insuficiente");
        }

        estoqueExistente.setQuantidade(novaQuantidade);
        return estoqueRepository.save(estoqueExistente);
    }

    public Estoque atualizarEstoque(EstoqueDto estoqueDto, String produto){
        Estoque estoqueatualizado = estoqueRepository.findByProdutoEqualsIgnoreCase(produto);
        if (estoqueatualizado != null) {
            var novoEstoque = estoqueatualizado.getQuantidade() + estoqueDto.getQuantidade();

            estoqueatualizado.setQuantidade(novoEstoque);
        }

        return estoqueRepository.save(Objects.requireNonNull(estoqueatualizado));
    }

    public Estoque retiradaCadastrado(EstoqueDto estoqueDto) {
        Estoque estoqueExistente = estoqueRepository.findByProdutoEqualsIgnoreCase(estoqueDto.getProduto());
        if(estoqueExistente == null){
            throw new RuntimeException("Estoque não disponivel!");
        }

        int novaQuantidade = estoqueExistente.getQuantidade() - estoqueDto.getQuantidade();
        if(novaQuantidade < 0){
            throw new IllegalArgumentException("Quantidade disponivel insuficiente");
        }

        estoqueExistente.setQuantidade(novaQuantidade);
        return estoqueRepository.save(estoqueExistente);
    }

}
