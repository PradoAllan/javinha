package com.aprado.transacaoApi.model;

import java.time.OffsetDateTime;

public class TransacaoModel {

    private Double valor;
    private OffsetDateTime dataHora;

    public TransacaoModel() {}

    public TransacaoModel(Double valor, OffsetDateTime dataHora) {
        this.valor = valor;
        this.dataHora = dataHora;
    }

    public Double getValor() {
        return (this.valor);
    }

    public OffsetDateTime getDataHora() {
        return (this.dataHora);
    }
}
