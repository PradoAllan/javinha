package com.gmapg.botigas.dto;

import java.util.List;

public record DetalhesDesbloqueiosDTO(
    ContratoDTO contrato,
    long totalDesbloqueios,
    List<ContagemStatusDTO> porStatus,
    Pagina<DesbloqueioDTO> pagina
) {}
