package com.aprado.transacaoApi.repository;

import com.aprado.transacaoApi.model.TransacaoModel;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

@Repository
public class TransacaoRepository {

    private final List<TransacaoModel> transacaoArrayList = new ArrayList<>();

    public void addTransacao(TransacaoModel transacao) {
        this.transacaoArrayList.add(transacao);
    }

    public void deleteAll() {
        this.transacaoArrayList.clear();
    }

    public List<TransacaoModel> findAll() {
        return (this.transacaoArrayList);
    }

    public List<TransacaoModel> findUltimos60Segundos() {
        OffsetDateTime limite = OffsetDateTime.now().minusSeconds(60);

        return (this.transacaoArrayList
            .stream()
            .filter(transacao -> transacao.getDataHora().isAfter(limite))
            .collect(Collectors.toList())
        );
    }
}
