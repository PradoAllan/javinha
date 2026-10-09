package com.aprado.transacaoApi.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger log = LoggerFactory.getLogger(EstatisticaService.class);

    public EstatisticaDTO getStatistics() {
        log.debug("Generating statistics.");
        DoubleSummaryStatistics summaryStatistics = generateSummaryStatistics();
        boolean semTransacoes = summaryStatistics.getCount() == 0;

        
        EstatisticaDTO estatisticaDTO = new EstatisticaDTO(
            summaryStatistics.getCount(),
            summaryStatistics.getSum(),
            semTransacoes ? 0.0 : summaryStatistics.getAverage(),
            semTransacoes ? 0.0 : summaryStatistics.getMin(),
            semTransacoes ? 0.0 : summaryStatistics.getMax()
        );
        log.info("Statistics generated with {} transactions.", summaryStatistics.getCount());
        return estatisticaDTO;
    }
    
    // Preciso modificar a forma como pego as transacoes dos ultimos X segundos.
    private DoubleSummaryStatistics generateSummaryStatistics() {
        log.debug("Collecting transaction from the last {} seconds.", this.statisticsTime);
        DoubleSummaryStatistics summaryStatistics = new DoubleSummaryStatistics();
        OffsetDateTime limit = OffsetDateTime.now().minusSeconds(this.statisticsTime);
        List<TransacaoModel> transacaoList = transacaoRepository.findByDataHoraAfter(limit);

        for (TransacaoModel transacao: transacaoList) {
            summaryStatistics.accept(transacao.getValor());
        }

        log.debug("{} transactions collected.", transacaoList.size());
        return summaryStatistics;
    }
}
