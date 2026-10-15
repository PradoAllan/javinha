package com.gmapg.botigas.service;

import org.springframework.stereotype.Service;

import com.gmapg.botigas.repository.ContratoRepository;

@Service 
public class ContratoService {
    
    private final ContratoRepository contratoRepository;

    public ContratoService(ContratoRepository contratoRepository) {
        this.contratoRepository = contratoRepository;
    }
}
