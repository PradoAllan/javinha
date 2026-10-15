package com.gmapg.botigas.dto;

import java.util.List;

public record ResumoContratoDTO(
    ContratoDTO contrato,
    long totalDesbloqueios,
    List<ContagemStatusDTO> porStatus
) {}
