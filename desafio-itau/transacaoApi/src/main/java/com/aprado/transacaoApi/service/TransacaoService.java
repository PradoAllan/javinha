package com.aprado.transacaoApi.service;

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

    public void addTransacao(TransacaoDTO dto) {
        TransacaoModel transacao = new TransacaoModel(dto.valor(), dto.dataHora());
        transacaoRepository.addTransacao(transacao);
    }

    public void deleteAll() {
        transacaoRepository.deleteAll();
    }
    
    // Aqui teremos um Repository.
    // O repository vai ser responsável por intermediar a
    // camada de Serviço (lógica de negócio) da camada de
    // dados.
}
