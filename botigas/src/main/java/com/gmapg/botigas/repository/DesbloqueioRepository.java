package com.gmapg.botigas.repository;

import java.util.List;

import com.gmapg.botigas.model.Desbloqueios;

public interface DesbloqueioRepository extends ReadOnlyRepository<Desbloqueios, String> {
    List<Desbloqueios> findByProcessoInstrutivoId(String contratoId);
    List<Desbloqueios> findByProcessoInstrutivo_InstituicaoParceira_Id(String instituicaoId);

}
