package com.aprado.transacaoApi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Clock;
import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

import com.aprado.transacaoApi.repository.TransacaoRepository;
import com.aprado.transacaoApi.dto.EstatisticaDTO;
import com.aprado.transacaoApi.model.TransacaoModel;

@Service
@ConfigurationProperties 
public class EstatisticaService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    public EstatisticaDTO getStatistics() {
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
    
    // Preciso modificar a forma como pego as transacoes dos ultimos X segundos.
    private DoubleSummaryStatistics generateSummaryStatistics() {
        DoubleSummaryStatistics summaryStatistics = new DoubleSummaryStatistics();
        OffsetDateTime limit = OffsetDateTime.now().minusSeconds(60);
        List<TransacaoModel> transacaoList = transacaoRepository.findAll()
                        .stream()
                        .filter(transacao -> transacao.getDataHora().isAfter(limit))
                        .toList();

        for (TransacaoModel transacao: transacaoList) {
            summaryStatistics.accept(transacao.getValor());
        }

        return summaryStatistics;
    }
}
