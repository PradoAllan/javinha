package com.aprado.transacaoApi.repository;

import com.aprado.transacaoApi.model.TransacaoModel;
import java.util.List;
import java.time.OffsetDateTime;
import java.util.ArrayList;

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

    public List<TransacaoModel> findByDataHoraAfter(OffsetDateTime limit) {
        return (this.transacaoArrayList
            .stream()
            .filter(transacao -> transacao.getDataHora().isAfter(limit))
            .toList()
        );
    }

    public int getTransacaoCount() {
        return (this.transacaoArrayList.size());
    }
}
