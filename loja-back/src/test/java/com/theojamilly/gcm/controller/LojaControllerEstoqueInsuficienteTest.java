package com.theojamilly.gcm.controller;

import com.theojamilly.gcm.service.LojaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.json.JsonCompareMode;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class LojaControllerEstoqueInsuficienteTest {

    private LojaService lojaService;
    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        lojaService = new LojaService();
        mockMvc = MockMvcBuilders.standaloneSetup(new LojaController(lojaService))
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void saidaEstoqueDeveRetornar409ComMensagemExataQuandoEstoqueForInsuficiente() throws Exception {
        lojaService.cadastrarProduto(202, new BigDecimal("35.00"));
        lojaService.entradaEstoque(202, 5);

        mockMvc.perform(put("/loja/produto/202/saida")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quantidade\": 10}"))
                .andExpect(status().isConflict())
                .andExpect(content().json("{\"erro\": \"Estoque insuficiente para o produto 202\"}", JsonCompareMode.STRICT));
    }

    @Test
    void realizarVendaDeveRetornar409ComMensagemExataQuandoEstoqueForInsuficiente() throws Exception {
        lojaService.cadastrarProduto(302, new BigDecimal("30.50"));
        lojaService.entradaEstoque(302, 2);

        mockMvc.perform(post("/loja/venda")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"itens\": [{\"codigo\": 302, \"quantidade\": 5}]}"))
                .andExpect(status().isConflict())
                .andExpect(content().json("{\"erro\": \"Estoque insuficiente para o produto 302\"}", JsonCompareMode.STRICT));
    }
}
