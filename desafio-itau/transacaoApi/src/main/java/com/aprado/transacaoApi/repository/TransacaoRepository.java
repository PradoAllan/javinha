package com.aprado.transacaoApi.repository;

import com.aprado.transacaoApi.model.TransacaoModel;
import java.util.List;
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

    // Excluir
    public List<TransacaoModel> findAll() {
        return (this.transacaoArrayList);
    }
}
