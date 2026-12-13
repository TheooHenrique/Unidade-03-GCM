package com.theojamilly.gcm.dto;

import com.theojamilly.gcm.model.TipoProduto;
import java.math.BigDecimal;

public record CadastrarProdutoRequest(Integer codigo, BigDecimal preco, TipoProduto tipo, Integer estoque) {
    public CadastrarProdutoRequest(Integer codigo, BigDecimal preco) {
        this(codigo, preco, null, null);
    }

    public CadastrarProdutoRequest(Integer codigo, BigDecimal preco, TipoProduto tipo) {
        this(codigo, preco, tipo, null);
    }
}
