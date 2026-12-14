package com.sistema.produtos.controller;

import com.sistema.produtos.dto.ProdutoDto;
import com.sistema.produtos.model.Produto;
import com.sistema.produtos.service.ProdutoService;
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
    public ResponseEntity<Produto> adicionarProduto(@Valid @RequestBody ProdutoDto produto){
        Produto produtoSalvo = produtoService.salvar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    @PatchMapping("/atualizar/produto")
    public ResponseEntity<ProdutoDto> atualizarProduto(@Valid @RequestBody ProdutoDto produto){
        produtoService.atualizar(produto);
        return ResponseEntity.status(HttpStatus.OK).body(produto);
    }
}
