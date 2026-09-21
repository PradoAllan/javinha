package com.aprado.transacaoApi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;


import org.springframework.beans.factory.annotation.Autowired;

import com.aprado.transacaoApi.dto.EstatisticaDTO;
import com.aprado.transacaoApi.service.EstatisticaService;

@RestController
@RequestMapping("/estatistica")
public class EstatisticaController {

    @Autowired
    EstatisticaService estatisticaService;
    
    @GetMapping
    private EstatisticaDTO findAll() {
        // ver as regras de negócio deste endpoint
        // pensar na melhor forma de pegar as transacoes dos ultimos X segundos
        // implementar paginação
        return estatisticaService.calculateEstatistica();
    }
}
