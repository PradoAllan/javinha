package com.aprado.transacaoApi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

import com.aprado.transacaoApi.repository.TransacaoRepository;
import com.aprado.transacaoApi.dto.EstatisticaDTO;
import com.aprado.transacaoApi.model.TransacaoModel;

@Service
public class EstatisticaService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Value("${statistics.time:60}")
    private Long statisticsTime;

    public EstatisticaDTO getStatistics() {
        System.out.println("Statistics time -> " + statisticsTime);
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
        OffsetDateTime limit = OffsetDateTime.now().minusSeconds(this.statisticsTime);
        List<TransacaoModel> transacaoList = transacaoRepository.findByDataHoraAfter(limit);

        for (TransacaoModel transacao: transacaoList) {
            summaryStatistics.accept(transacao.getValor());
        }

        return summaryStatistics;
    }
}
