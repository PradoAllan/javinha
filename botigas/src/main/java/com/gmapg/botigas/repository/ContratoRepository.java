package com.gmapg.botigas.repository;

import java.util.List;

import com.gmapg.botigas.model.Contratos;

public interface ContratoRepository extends ReadOnlyRepository<Contratos, String> {
    List<Contratos> findByInstituicaoParceiraId(String instituicaoId);
    List<Contratos> findByVigenteTrue();

}
