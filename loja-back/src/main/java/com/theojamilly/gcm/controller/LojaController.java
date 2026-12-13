package com.theojamilly.gcm.controller;

import com.theojamilly.gcm.dto.CadastrarProdutoRequest;
import com.theojamilly.gcm.dto.ConsultarEstoqueResponse;
import com.theojamilly.gcm.dto.EntradaEstoqueRequest;
import com.theojamilly.gcm.dto.EntradaEstoqueResponse;
import com.theojamilly.gcm.dto.VendaRequest;
import com.theojamilly.gcm.dto.VendaResponse;
import com.theojamilly.gcm.dto.SaidaEstoqueRequest;
import com.theojamilly.gcm.dto.SaidaEstoqueResponse;
import com.theojamilly.gcm.dto.ReajusteRequest;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.service.LojaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.theojamilly.gcm.service.LojaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.theojamilly.gcm.exception.DadosInvalidosException;
import com.theojamilly.gcm.model.Produto;
import com.theojamilly.gcm.service.LojaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
import java.util.List;

@AllArgsConstructor
@RestController 
@RequestMapping("/loja")
public class LojaController {
    private final LojaService lojaService;

    @PostMapping("/produto")
    public ResponseEntity<Produto> cadastrarProduto(@RequestBody CadastrarProdutoRequest request) {
	if (request == null) {
	    throw new DadosInvalidosException("Corpo da requisição ausente.");
	}
	Produto criado = lojaService.cadastrarProduto(request.codigo(), request.preco(), request.tipo(), request.estoque());
	return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping("/produto/{codigo}/estoque")
    public ResponseEntity<ConsultarEstoqueResponse> consultarEstoque(@PathVariable Integer codigo) {
        Integer estoque = lojaService.consultarEstoque(codigo);
        return ResponseEntity.ok(new ConsultarEstoqueResponse(codigo, estoque));
    }

    @PutMapping("/produto/{codigo}/entrada")
    public ResponseEntity<EntradaEstoqueResponse> entradaEstoque(
            @PathVariable Integer codigo,
            @RequestBody EntradaEstoqueRequest request) {
        if (request == null) {
            throw new DadosInvalidosException("Corpo da requisição ausente.");
        }
        Integer novoEstoque = lojaService.entradaEstoque(codigo, request.quantidade());
        return ResponseEntity.ok(new EntradaEstoqueResponse(codigo, novoEstoque));
    }

    @PostMapping("/venda")
    public ResponseEntity<VendaResponse> realizarVenda(@RequestBody(required = false) VendaRequest request) {
        if (request == null) {
            throw new DadosInvalidosException("Corpo da requisição ausente.");
        }
        VendaResponse response = lojaService.realizarVenda(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/produto/{codigo}/saida")
    public ResponseEntity<SaidaEstoqueResponse> saidaEstoque(
            @PathVariable Integer codigo,
            @RequestBody(required = false) SaidaEstoqueRequest request) {
        if (request == null) {
            throw new DadosInvalidosException("Corpo da requisição ausente.");
        }
        Integer novoEstoque = lojaService.saidaEstoque(codigo, request.quantidade());
        return ResponseEntity.ok(new SaidaEstoqueResponse(codigo, novoEstoque));
    }

    @PutMapping("/produto/reajuste")
    public ResponseEntity<List<Produto>> reajustarProdutosImportados(@RequestBody ReajusteRequest request) {
        if (request == null) {
            throw new DadosInvalidosException("Corpo da requisição ausente.");
        }
        List<Produto> atualizados = lojaService.reajustarProdutosImportados(request.taxa());
        return ResponseEntity.ok(atualizados);
    }
}
