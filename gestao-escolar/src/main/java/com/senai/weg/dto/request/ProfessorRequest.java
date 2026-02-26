package com.senai.weg.dto.request;

public record ProfessorRequest(
        String nome,
        String email,
        String disciplina
) {}
