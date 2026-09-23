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
    
    // colocar o default value a partir do application.properties também,
    @GetMapping
    public EstatisticaDTO generateStatistics() {
        return estatisticaService.getStatistics();
    }
}
