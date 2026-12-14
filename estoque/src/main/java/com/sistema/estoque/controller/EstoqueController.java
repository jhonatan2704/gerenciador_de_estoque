package com.sistema.estoque.controller;

import com.sistema.estoque.dto.EstoqueDto;
import com.sistema.estoque.model.Estoque;
import com.sistema.estoque.service.EstoqueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class EstoqueController {
    private final EstoqueService estoqueService;
    public EstoqueController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }


    @GetMapping("/estoque")
    public ResponseEntity<List<Estoque>> findAll(){
        return ResponseEntity.status(HttpStatus.OK).body(estoqueService.findAll());
    }

    @PostMapping("/adicionar/estoque")
    public ResponseEntity<EstoqueDto> adicionar(@RequestBody EstoqueDto estoque){
        estoqueService.adicionar(estoque);
        return ResponseEntity.status(HttpStatus.CREATED).body(estoque);
    }

    @PostMapping("/estoque/retirada")
    public ResponseEntity<EstoqueDto> retirarEstoque(@RequestBody EstoqueDto estoque){
        estoqueService.retirada(estoque);
        return ResponseEntity.status(HttpStatus.OK).body(estoque);
    }

    @PatchMapping("/atualizar/estoque/{produto}")
    public ResponseEntity<EstoqueDto> atualizar(@PathVariable String produto, @RequestBody EstoqueDto estoque){
        estoqueService.atualizarEstoque(estoque, produto);
        return ResponseEntity.status(HttpStatus.OK).body(estoque);
    }

    @PostMapping("/retirada/cadastrado")
    public ResponseEntity<EstoqueDto> retiradaCadastrado(@RequestBody EstoqueDto estoque){
        estoqueService.retiradaCadastrado(estoque);
        return ResponseEntity.status(HttpStatus.OK).body(estoque);
    }
}
