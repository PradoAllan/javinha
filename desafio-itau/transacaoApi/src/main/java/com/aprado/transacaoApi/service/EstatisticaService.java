package com.aprado.transacaoApi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.DoubleSummaryStatistics;
import java.util.List;

import com.aprado.transacaoApi.repository.TransacaoRepository;
import com.aprado.transacaoApi.dto.EstatisticaDTO;
import com.aprado.transacaoApi.model.TransacaoModel;

@Service 
public class EstatisticaService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public EstatisticaDTO calculateEstatistica() {
        DoubleSummaryStatistics summaryStatistics = generateSummaryStatistics();
        boolean semTransacoes = summaryStatistics.getCount() == 0;

        EstatisticaDTO estatisticaDTO = new EstatisticaDTO(
            summaryStatistics.getCount(),
            summaryStatistics.getSum(),
            semTransacoes ? 0.0 : summaryStatistics.getAverage(),
            semTransacoes ? 0.0 : summaryStatistics.getMin(),
            semTransacoes ? 0.0 : summaryStatistics.getMax()
        );  

        return estatisticaDTO;
    }

    private DoubleSummaryStatistics generateSummaryStatistics() {
        DoubleSummaryStatistics summaryStatistics = new DoubleSummaryStatistics();
        List<TransacaoModel> transacaoList = transacaoRepository.findUltimos60Segundos();

        for (TransacaoModel transacao: transacaoList) {
            summaryStatistics.accept(transacao.getValor());
        }

        return summaryStatistics;
    }
}
