package com.gmapg.botigas.service;

import org.springframework.stereotype.Service;

import com.gmapg.botigas.repository.DesbloqueioRepository;

@Service 
public class DesbloqueioService {
    
    private final DesbloqueioRepository desbloqueioRepository;

    public DesbloqueioService(DesbloqueioRepository desbloqueioRepository) {
        this.desbloqueioRepository = desbloqueioRepository;
    }
}
