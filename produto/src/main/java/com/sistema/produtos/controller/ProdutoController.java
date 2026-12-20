package com.sistema.produtos.controller;

import com.sistema.produtos.dto.ProdutoDto;
import com.sistema.produtos.model.Produto;
import com.sistema.produtos.service.ProdutoService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProdutoController {
    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/produtos")
    public ResponseEntity<List<Produto>> findAll() {
        List<Produto> produtos = produtoService.findByAll();
        return ResponseEntity.status(HttpStatus.OK).body(produtos);
    }

    @PostMapping("/adicionar/produtos")
    @CircuitBreaker(name = "verificaProdutoDisponivel", fallbackMethod = "erroAoAdicionarProduto")
    public ResponseEntity<Produto> adicionarProduto(@Valid @RequestBody ProdutoDto produto){
        Produto produtoSalvo = produtoService.salvar(produto, false);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    @PatchMapping("/atualizar/produto")
    @CircuitBreaker(name = "verificaProdutoDisponivel", fallbackMethod = "erroAoAdicionarProduto")
    public ResponseEntity<ProdutoDto> atualizarProduto(@Valid @RequestBody ProdutoDto produto){
        produtoService.atualizar(produto, false);
        return ResponseEntity.status(HttpStatus.OK).body(produto);
    }

    public ResponseEntity<Produto> erroAoAdicionarProduto(@Valid @RequestBody ProdutoDto produto, Exception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(produtoService.salvar(produto, true));
    }
}
