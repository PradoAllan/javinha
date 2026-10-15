package com.gmapg.botigas.dto;

import java.util.List;

public record ResumoInstituicaoDTO(
    String id,
    long totalContratos,
    long totalDesbloqueios,
    List<ContagemStatusDTO> porStatus
) {}
