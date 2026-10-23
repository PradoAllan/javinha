package com.gmapg.botigas.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.ArrayList;

import com.gmapg.botigas.model.Instituicao;
import com.gmapg.botigas.repository.InstituicaoRepository;

@Service
public class InstituicaoService {
    
    private static final Logger log = LoggerFactory.getLogger(InstituicaoService.class);
    private final InstituicaoRepository instituicaoRepository;

    public InstituicaoService(InstituicaoRepository instituicaoRepository) {
        this.instituicaoRepository = instituicaoRepository;
    }

    public List<String> findAllInstituicoes() {
        List<String> instituicoesToReturn = new ArrayList<>();
        List<Instituicao> instituicoes = instituicaoRepository.findAll();
        log.debug("Returning {} instituicoes.", instituicoes.size());

        for (Instituicao instituicao: instituicoes) {
            instituicoesToReturn.add(instituicao.getId());
        }

        return (instituicoesToReturn);
    }

    public String findInstituicaoById(String id) {
        return (instituicaoRepository.findById(id).toString());
    }
}
