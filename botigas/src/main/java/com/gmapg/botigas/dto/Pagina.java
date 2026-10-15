package com.gmapg.botigas.dto;

import java.util.List;

public record Pagina<T>(
    List<T> itens,
    int atual,
    int totalPaginas
) {}
