package com.sistema.produtos.utils;

import com.sistema.produtos.dto.ProdutoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient("estoque")
public interface verificacaoDeEstoque {
    @RequestMapping(method = RequestMethod.POST, value = "/estoque/retirada")
    ProdutoDto obterProduto(@RequestBody ProdutoDto produto);

    @RequestMapping(method = RequestMethod.POST, value = "/retirada/cadastrado")
    ProdutoDto obterEstoque(@RequestBody ProdutoDto produtoDto);
}
