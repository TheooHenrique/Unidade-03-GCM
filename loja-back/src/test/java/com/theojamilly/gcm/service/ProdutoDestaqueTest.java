package com.theojamilly.gcm.service;

import com.theojamilly.gcm.dto.ItemVendaRequest;
import com.theojamilly.gcm.dto.VendaRequest;
import com.theojamilly.gcm.model.Produto;
import com.theojamilly.gcm.model.TipoProduto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProdutoDestaqueTest {

    private LojaService lojaService;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
    }

    @Test
    void deveCadastrarProdutoComoNormalQuandoTipoNaoForInformado() {
        Produto produto = lojaService.cadastrarProduto(1, new BigDecimal("50.00"), null);

        assertEquals(TipoProduto.NORMAL, produto.getTipo());
        assertNull(produto.getPopularidade());
    }

    @Test
    void deveCadastrarProdutoDestaqueCom10PontosDePopularidade() {
        Produto produto = lojaService.cadastrarProduto(2, new BigDecimal("80.00"), TipoProduto.DESTAQUE);

        assertEquals(TipoProduto.DESTAQUE, produto.getTipo());
        assertEquals(10, produto.getPopularidade());
    }

    @Test
    void deveSomarUmPontoParaCadaDezUnidadesVendidasDeProdutoDestaque() {
        Produto destaque = lojaService.cadastrarProduto(2, new BigDecimal("80.00"), TipoProduto.DESTAQUE);
        lojaService.entradaEstoque(2, 100);

        // Venda de 54 unidades = +5 pontos (10 + 5 = 15)
        lojaService.realizarVenda(new VendaRequest(List.of(new ItemVendaRequest(2, 54))));
        assertEquals(15, destaque.getPopularidade());

        // Venda de 9 unidades = +0 pontos (mantém 15)
        lojaService.realizarVenda(new VendaRequest(List.of(new ItemVendaRequest(2, 9))));
        assertEquals(15, destaque.getPopularidade());
    }
}
