package com.theojamilly.gcm.service;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.model.Produto;
import com.theojamilly.gcm.model.TipoProduto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProdutoImportadoTest {

    private LojaService lojaService;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
    }

    @Test
    void deveCadastrarProdutoImportadoComAtributosOriginais() {
        Produto importado = lojaService.cadastrarProduto(10, new BigDecimal("200.00"), TipoProduto.IMPORTADO);

        assertEquals(10, importado.getCodigo());
        assertEquals(new BigDecimal("200.00"), importado.getPreco());
        assertEquals(0, importado.getEstoque());
        assertEquals(TipoProduto.IMPORTADO, importado.getTipo());
    }

    @Test
    void deveAplicarReajusteApenasNosProdutosImportados() {
        Produto normal = lojaService.cadastrarProduto(1, new BigDecimal("100.00"), TipoProduto.NORMAL);
        Produto destaque = lojaService.cadastrarProduto(2, new BigDecimal("150.00"), TipoProduto.DESTAQUE);
        Produto importado1 = lojaService.cadastrarProduto(3, new BigDecimal("200.00"), TipoProduto.IMPORTADO);
        Produto importado2 = lojaService.cadastrarProduto(4, new BigDecimal("50.00"), TipoProduto.IMPORTADO);

        List<Produto> reajustados = lojaService.reajustarProdutosImportados(new BigDecimal("10.5"));

        assertEquals(2, reajustados.size());
        assertEquals(new BigDecimal("221.00"), importado1.getPreco());
        assertEquals(new BigDecimal("55.25"), importado2.getPreco());

        // Garante que NORMAL e DESTAQUE não foram alterados
        assertEquals(new BigDecimal("100.00"), normal.getPreco());
        assertEquals(new BigDecimal("150.00"), destaque.getPreco());
    }

    @Test
    void deveRejeitarTaxaInvalidaNoReajuste() {
        assertThrows(DadosInvalidosException.class, () -> lojaService.reajustarProdutosImportados(null));
        assertThrows(DadosInvalidosException.class, () -> lojaService.reajustarProdutosImportados(BigDecimal.ZERO));
        assertThrows(DadosInvalidosException.class, () -> lojaService.reajustarProdutosImportados(new BigDecimal("-5.0")));
    }
}
