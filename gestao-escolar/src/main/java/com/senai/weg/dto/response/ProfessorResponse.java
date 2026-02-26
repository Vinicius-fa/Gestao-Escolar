package com.senai.weg.dto.response;

public record ProfessorResponse(
        long id,
        String nome,
        String email,
        String disciplina
) {}
