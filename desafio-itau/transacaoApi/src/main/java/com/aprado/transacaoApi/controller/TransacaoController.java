package com.aprado.transacaoApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import com.aprado.transacaoApi.dto.TransacaoDTO;

@RestController()
@RequestMapping("/transacao")
public class TransacaoController {

    // Teremos um Service aqui.
    // O service vai ser responsável por receber o DTO e aplicar as
    // regras de negócio para validar o DTO.

    @PostMapping
    private ResponseEntity<Void> createTransacao(@Valid @RequestBody TransacaoDTO transacao) {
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
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    private ResponseEntity<Void> deleteTransacao() {
        // ver as regras de negócio deste endpoint
        return ResponseEntity.ok().build();
    }

}
