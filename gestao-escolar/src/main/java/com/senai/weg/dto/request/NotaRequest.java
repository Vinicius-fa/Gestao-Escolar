package com.senai.weg.dto.request;

public record NotaRequest(
        Long alunoId,
        Long aulaId,
        double valor
) {}
