package com.aprado.transacaoApi.service;

import org.junit.jupiter.api.Test;

import com.aprado.transacaoApi.dto.TransacaoDTO;
import com.aprado.transacaoApi.repository.TransacaoRepository;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import java.time.OffsetDateTime;

import org.junit.jupiter.api.BeforeEach;

public class TransacaoServiceTests {
    
    private TransacaoService transacaoService;
    private TransacaoRepository transacaoRepositoryMock;

    @BeforeEach
    public void initService() {
        transacaoRepositoryMock = mock(TransacaoRepository.class);
        transacaoService = new TransacaoService(transacaoRepositoryMock);
    }

    @Test
    public void shouldAddNewTransacao() {
        TransacaoDTO transacao = new TransacaoDTO(123.45, OffsetDateTime.now());

        transacaoService.addTransacao(transacao);

        verify(transacaoRepositoryMock).addTransacao(any());
    }

}
