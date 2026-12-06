package com.theojamilly.gcm.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor 
@Data
public class Produto {
    private Integer codigo;
    private BigDecimal preco;
    private Integer estoque;
    private TipoProduto tipo;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer popularidade;

    // Mantém compatibilidade com o código e testes existentes (assume NORMAL)
    public Produto(Integer codigo, BigDecimal preco, Integer estoque) {
        this(codigo, preco, estoque, TipoProduto.NORMAL);
    }

    // Construtor usado no cadastro com tipo informado
    public Produto(Integer codigo, BigDecimal preco, Integer estoque, TipoProduto tipo) {
        this.codigo = codigo;
        this.preco = preco;
        this.estoque = estoque;
        this.tipo = (tipo != null) ? tipo : TipoProduto.NORMAL;
        if (this.tipo == TipoProduto.DESTAQUE) {
            this.popularidade = 10;
        }
    }
}


