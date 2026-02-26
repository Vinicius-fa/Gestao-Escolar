package com.senai.weg.dto.response;

public record NotaResponse(
        long id,
        String alunoNome,
        String aulaAssunto,
        double valor
) {}
