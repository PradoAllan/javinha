package com.aprado.transacaoApi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aprado.transacaoApi.repository.TransacaoRepository;
import com.aprado.transacaoApi.model.TransacaoModel;
import com.aprado.transacaoApi.dto.TransacaoDTO;

// Esse cara vai ser o Service responsável por aplicar
// a regra de negócio no DTO recebido pelo Controller.
@Service 
public class TransacaoService {

    @Autowired 
    private TransacaoRepository transacaoRepository;

    private static final Logger log = LoggerFactory.getLogger(TransacaoService.class);

    public void addTransacao(TransacaoDTO dto) {
        log.info("Adicionando nova transacao no valor {}.", dto.valor());
        TransacaoModel transacao = new TransacaoModel(dto.valor(), dto.dataHora());
        transacaoRepository.addTransacao(transacao);
        log.info("Transacao no valor {} adicionada.", dto.valor());
    }

    public void deleteAll() {
        log.info("Deletando todas as transacoes.");
        transacaoRepository.deleteAll();
        log.info("Transacoes deletadas.");
    }
    
    // Aqui teremos um Repository.
    // O repository vai ser responsável por intermediar a
    // camada de Serviço (lógica de negócio) da camada de
    // dados.
}
