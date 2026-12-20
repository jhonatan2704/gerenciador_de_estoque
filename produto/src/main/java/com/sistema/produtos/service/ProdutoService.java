package com.sistema.produtos.service;

import com.sistema.produtos.dto.ProdutoDto;
import com.sistema.produtos.model.Produto;
import com.sistema.produtos.model.Status;
import com.sistema.produtos.repository.ProdutoRepository;
import com.sistema.produtos.utils.verificacaoDeEstoque;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {
    private final verificacaoDeEstoque verificacaoDeEstoque;
    private final ProdutoRepository produtoRepository;
    public ProdutoService(verificacaoDeEstoque verificacaoDeEstoque, ProdutoRepository produtoRepository) {
        this.verificacaoDeEstoque = verificacaoDeEstoque;
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> findByAll() {
        return produtoRepository.findAll();
    }

    public Produto salvar(ProdutoDto produtoDto, boolean erroDeBusca) {
        Status status = null;

        if (erroDeBusca) {
            Produto produto = new Produto();
            status = Status.ERRO_CONSULTA_ESTOQUE;
            produto.setEstoqueAtivo(status);
            return produto;
        }

        ProdutoDto estoqueDisponivel = verificacaoDeEstoque.obterProduto(produtoDto);

        if (estoqueDisponivel != null) {
            Produto produto = new Produto();
            produto.setProduto(produtoDto.getProduto());
            produto.setQuantidade(produtoDto.getQuantidade());
            produto.setEstoqueAtivo(status);
            produtoRepository.save(produto);
            return produto;
        }
        return null;
    }

    public Produto atualizar(ProdutoDto produto, boolean erroBusca) {

        Produto produtoDisponivel = produtoRepository.findByProdutoEqualsIgnoreCase(produto.getProduto());

        if (erroBusca) {
            produtoDisponivel.setEstoqueAtivo(Status.ERRO_CONSULTA_ESTOQUE);
            return produtoDisponivel;
        }

        if (produtoDisponivel != null) {
            ProdutoDto produtoAtualizado = verificacaoDeEstoque.obterEstoque(produto);
            if (produtoAtualizado != null) {
                int soma = produtoAtualizado.getQuantidade() + produto.getQuantidade();
                produtoDisponivel.setQuantidade(soma);
            }
            return produtoRepository.save(produtoDisponivel);
        }
        return null;
    }
}
