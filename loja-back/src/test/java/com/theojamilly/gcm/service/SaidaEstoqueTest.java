package com.theojamilly.gcm.service;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.exception.EstoqueInsuficienteException;
import com.theojamilly.gcm.exception.ProdutoNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SaidaEstoqueTest {
    private LojaService lojaService;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
    }

    @Test
    void deveSubtrairQuantidadeDoEstoqueNoCasoNormal() {
        lojaService.cadastrarProduto(201, new BigDecimal("59.90"));
        lojaService.entradaEstoque(201, 20);

        Integer novoEstoque = lojaService.saidaEstoque(201, 7);

        assertEquals(13, novoEstoque);
        assertEquals(13, lojaService.consultarEstoque(201));
    }

    @Test
    void deveLancarExcecaoParaProdutoInexistente() {
        assertThrows(ProdutoNaoEncontradoException.class, () -> {
            lojaService.saidaEstoque(999, 5);
        });
    }

    @Test
    void deveLancarExcecaoENaoAlterarEstoqueQuandoSaidaForMaiorQueEstoque() {
        lojaService.cadastrarProduto(202, new BigDecimal("35.00"));
        lojaService.entradaEstoque(202, 10);

        EstoqueInsuficienteException ex = assertThrows(EstoqueInsuficienteException.class, () -> {
            lojaService.saidaEstoque(202, 15);
        });

        assertEquals("Estoque insuficiente para o produto 202", ex.getMessage());
        assertEquals(10, lojaService.consultarEstoque(202));
    }

    @Test
    void devePermitirSaidaIgualAoEstoqueAtualDeixandoSaldoZero() {
        lojaService.cadastrarProduto(204, new BigDecimal("25.00"));
        lojaService.entradaEstoque(204, 10);

        Integer novoEstoque = lojaService.saidaEstoque(204, 10);

        assertEquals(0, novoEstoque);
        assertEquals(0, lojaService.consultarEstoque(204));
    }

    @Test
    void deveLancarExcecaoENaoAlterarEstoqueQuandoQuantidadeForInvalida() {
        lojaService.cadastrarProduto(203, new BigDecimal("40.00"));
        lojaService.entradaEstoque(203, 10);

        assertThrows(DadosInvalidosException.class, () -> lojaService.saidaEstoque(203, 0));
        assertThrows(DadosInvalidosException.class, () -> lojaService.saidaEstoque(203, -2));

        assertEquals(10, lojaService.consultarEstoque(203));
    }
}
