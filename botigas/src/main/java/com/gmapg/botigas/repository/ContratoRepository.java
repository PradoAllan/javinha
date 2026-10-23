package com.gmapg.botigas.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.Query;

import com.gmapg.botigas.model.Contratos;

public interface ContratoRepository extends ReadOnlyRepository<Contratos, String> {
    List<Contratos> findByInstituicaoParceiraId(String instituicaoId);
    List<Contratos> findByVigenteTrue();

    @Query("SELECT DISTINCT c.instituicaoParceira.id FROM Contratos c WHERE c.vigente = true")
    Set<String> findInstituicaoIdsComContratoVigente();

}
