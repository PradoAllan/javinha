package com.aprado.transacaoApi.repository;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.OffsetDateTime;
import java.util.List;

import com.aprado.transacaoApi.model.TransacaoModel;

public class TransacaoRepositoryTests {
    
    private TransacaoRepository transacaoRepository = new TransacaoRepository();

    @Test 
    public void shouldAddNewTransacao() {
        TransacaoModel transacao = new TransacaoModel(123.45, OffsetDateTime.now());

        transacaoRepository.addTransacao(transacao);

        var count = transacaoRepository.getTransacaoCount();
        assertThat(count).isEqualTo(1);
    }

    @Test 
    public void shouldDeleteAllTransacoes() {
        TransacaoModel transacao = new TransacaoModel(123.45, OffsetDateTime.now());
        transacaoRepository.addTransacao(transacao);
        transacao = new TransacaoModel(42.0, OffsetDateTime.now());
        transacaoRepository.addTransacao(transacao);

        transacaoRepository.deleteAll();
        var count = transacaoRepository.getTransacaoCount();

        assertThat(count).isEqualTo(0);
    }

    @Test 
    public void shouldReturnOnlyTransacoesAfterTheLimit() {
        TransacaoModel transacaoAntiga = new TransacaoModel(42.0, OffsetDateTime.now().minusMinutes(5L));
        transacaoRepository.addTransacao(transacaoAntiga);
        TransacaoModel transacaoRecente = new TransacaoModel(123.45, OffsetDateTime.now());
        transacaoRepository.addTransacao(transacaoRecente);

        List<TransacaoModel> result = transacaoRepository.findByDataHoraAfter(OffsetDateTime.now().minusMinutes(1L));
        
        assertThat(result).containsExactly(transacaoRecente);
    }
}
