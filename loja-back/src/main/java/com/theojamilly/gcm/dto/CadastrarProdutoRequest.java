package com.theojamilly.gcm.dto;

import com.theojamilly.gcm.model.TipoProduto;
import java.math.BigDecimal;

public record CadastrarProdutoRequest(Integer codigo, BigDecimal preco, TipoProduto tipo) {
}
