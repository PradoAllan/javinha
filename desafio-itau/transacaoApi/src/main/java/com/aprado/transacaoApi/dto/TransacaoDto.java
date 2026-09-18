package com.aprado.transacaoApi.dto;

import java.time.OffsetDateTime;

public record TransacaoDto(Double valor, OffsetDateTime dataHora) {}
