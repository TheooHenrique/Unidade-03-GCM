package com.theojamilly.gcm.service;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.exception.ProdutoJaExisteException;
import com.theojamilly.gcm.model.Produto;
import com.theojamilly.gcm.model.TipoProduto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CadastrarProdutoTest {

    private LojaService lojaService;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
    }

    @Test
    void deveCadastrarProdutoComSucessoEEstoqueInicialZero() {
        Produto produto = lojaService.cadastrarProduto(101, new BigDecimal("49.90"));

        assertNotNull(produto);
        assertEquals(101, produto.getCodigo());
        assertEquals(new BigDecimal("49.90"), produto.getPreco());
        assertEquals(0, produto.getEstoque());
        assertEquals(0, lojaService.consultarEstoque(101));
    }

    @Test
    void deveFalharQuandoCodigoForNuloOuNaoPositivo() {
        BigDecimal precoValido = new BigDecimal("25.00");

        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.cadastrarProduto(null, precoValido);
        });

        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.cadastrarProduto(0, precoValido);
        });

        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.cadastrarProduto(-5, precoValido);
        });
    }

    @Test
    void devePermitirCadastrarProdutoComPrecoZero() {
        Produto produto = lojaService.cadastrarProduto(10, BigDecimal.ZERO);

        assertEquals(10, produto.getCodigo());
        assertEquals(BigDecimal.ZERO, produto.getPreco());
        assertEquals(0, produto.getEstoque());
    }

    @Test
    void deveFalharQuandoPrecoForNuloOuNegativo() {
        assertThrows(DadosInvalidosException.class, () -> lojaService.cadastrarProduto(10, null));
        assertThrows(DadosInvalidosException.class, () -> lojaService.cadastrarProduto(10, new BigDecimal("-0.01")));
        assertThrows(DadosInvalidosException.class, () -> lojaService.cadastrarProduto(10, new BigDecimal("-50.00")));
    }

    @Test
    void deveFalharQuandoJaExistirProdutoComOMesmoCodigo() {
        lojaService.cadastrarProduto(103, new BigDecimal("30.00"));

        assertThrows(ProdutoJaExisteException.class, () -> {
            lojaService.cadastrarProduto(103, new BigDecimal("45.00"));
        });
    }

    @Test
    void deveCadastrarProdutoComEstoqueInicialInformado() {
        Produto produto = lojaService.cadastrarProduto(123, new BigDecimal("59.90"), TipoProduto.NORMAL, 20);

        assertEquals(123, produto.getCodigo());
        assertEquals(new BigDecimal("59.90"), produto.getPreco());
        assertEquals(TipoProduto.NORMAL, produto.getTipo());
        assertEquals(20, produto.getEstoque());
        assertEquals(20, lojaService.consultarEstoque(123));
    }

    @Test
    void deveAssumirEstoqueZeroQuandoEstoqueNaoForInformado() {
        Produto produto = lojaService.cadastrarProduto(124, new BigDecimal("45.00"), TipoProduto.NORMAL, null);

        assertEquals(0, produto.getEstoque());
        assertEquals(0, lojaService.consultarEstoque(124));
    }

    @Test
    void deveRejeitarEstoqueInicialNegativo() {
        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.cadastrarProduto(125, new BigDecimal("30.00"), TipoProduto.NORMAL, -1);
        });
    }
}
