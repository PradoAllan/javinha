package com.aprado.transacaoApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {
    
    @GetMapping
    private ResponseEntity<Void> findAll() {
        // ver as regras de negócio deste endpoint
        // pensar na melhor forma de pegar as transacoes dos ultimos X segundos
        // implementar paginação
        return ResponseEntity.ok().build();
    }
}
