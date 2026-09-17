package com.aprado.transacaoApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.http.ResponseEntity;

@RestController()
@RequestMapping("/transacao")
public class TransacaoController {

    @PostMapping
    private ResponseEntity<Void> createTransacao() {
        // ver as regras de negócio deste endpoint
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    private ResponseEntity<Void> deleteTransacao() {
        // ver as regras de negócio deste endpoint
        return ResponseEntity.ok().build();
    }

}
