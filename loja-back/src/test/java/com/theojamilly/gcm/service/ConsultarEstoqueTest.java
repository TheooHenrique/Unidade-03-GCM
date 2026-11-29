package com.theojamilly.gcm.service;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.exception.ProdutoNaoEncontradoException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConsultarEstoqueTest {

    private LojaService lojaService;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
    }

    @Test
    void deveRetornarEstoqueZeroQuandoProdutoAcabarDeSerCadastrado() {
        lojaService.cadastrarProduto(201, new BigDecimal("49.90"));

        Integer estoque = lojaService.consultarEstoque(201);

        assertEquals(0, estoque);
    }

    @Test
    void deveRetornarSaldoAtualizadoAposMovimentacoesDeEstoque() {
        lojaService.cadastrarProduto(202, new BigDecimal("35.00"));
        lojaService.entradaEstoque(202, 15);
        lojaService.saidaEstoque(202, 4);

        Integer estoque = lojaService.consultarEstoque(202);

        assertEquals(11, estoque);
    }

    @Test
    void deveFalharQuandoCodigoForNuloOuNaoPositivo() {
        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.consultarEstoque(null);
        });

        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.consultarEstoque(0);
        });

        assertThrows(DadosInvalidosException.class, () -> {
            lojaService.consultarEstoque(-10);
        });
    }

    @Test
    void deveFalharQuandoProdutoNaoEstiverCadastrado() {
        assertThrows(ProdutoNaoEncontradoException.class, () -> {
            lojaService.consultarEstoque(999);
        });
    }
}