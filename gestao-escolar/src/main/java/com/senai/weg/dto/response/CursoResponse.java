package com.senai.weg.dto.response;

import com.senai.weg.model.Professor;

import java.util.List;

public record CursoResponse(
        long id,
        String nome,
        String email,
        List<Professor> listaProfessores
) {}
