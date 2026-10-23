package com.gmapg.botigas.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Set;

import com.gmapg.botigas.model.Instituicao;
import com.gmapg.botigas.repository.ContratoRepository;
import com.gmapg.botigas.repository.InstituicaoRepository;

@Service
public class InstituicaoService {
    
    private static final Logger log = LoggerFactory.getLogger(InstituicaoService.class);
    private final InstituicaoRepository instituicaoRepository;
    private final ContratoRepository contratoRepository;

    public InstituicaoService(InstituicaoRepository instituicaoRepository, ContratoRepository contratoRepository) {
        this.instituicaoRepository = instituicaoRepository;
        this.contratoRepository = contratoRepository;
    }

    public List<String> findAllInstituicoes() {
        List<String> instituicoesToReturn = new ArrayList<>();
        Set<String> instituicoesWithVigentes = contratoRepository.findInstituicaoIdsComContratoVigente();
        List<Instituicao> instituicoes = instituicaoRepository.findAll();
        log.debug("Returning {} instituicoes, with {} contratos vigentes.", instituicoes.size(), instituicoesWithVigentes.size());

        for (Instituicao instituicao: instituicoes) {
            instituicoesToReturn.add(instituicao.getId());
        }

        instituicoesToReturn.sort(Comparator.comparing(id -> !instituicoesWithVigentes.contains(id)));

        return (instituicoesToReturn);
    }
}
