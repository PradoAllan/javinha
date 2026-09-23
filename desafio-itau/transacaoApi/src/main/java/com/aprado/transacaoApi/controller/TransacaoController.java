package com.aprado.transacaoApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import com.aprado.transacaoApi.dto.TransacaoDTO;
import com.aprado.transacaoApi.service.TransacaoService;

@RestController()
@RequestMapping("/transacao")
public class TransacaoController {

    // Teremos um Service aqui.
    @Autowired 
    TransacaoService transacaoService;
    // O service vai ser responsável por receber o DTO e aplicar as
    // regras de negócio para validar o DTO.

    @PostMapping
    public ResponseEntity<Void> createTransacao(@Valid @RequestBody TransacaoDTO transacao) {
        // Validar coisas básicas do DTO dentro da camada de Controller é considerado
        // boas práticas e faz total sentido.
        // Geralmente se valida o formato dos dados.
        // -> Campos obrigatórios
        // -> Formatos e tipos
        // -> Limites de tamanho
        // -> Tipagem pura
        System.out.println("toString(): " + transacao.toString());
        System.out.println("valor(): " + transacao.valor());
        System.out.println("dataHora(): " + transacao.dataHora());
        System.out.println("objeto: " + transacao);

        transacaoService.addTransacao(transacao);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteTransacao() {
        // ver as regras de negócio deste endpoint
        transacaoService.deleteAll();
        return ResponseEntity.ok().body(null);
    }

    //EXCLUIR
    @GetMapping
    public List<TransacaoDTO> findAll() {
        return (transacaoService.findAll());
    }

}
