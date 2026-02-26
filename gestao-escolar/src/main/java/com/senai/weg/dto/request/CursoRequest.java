package com.senai.weg.dto.request;

import com.senai.weg.model.Professor;

import java.util.List;

public record CursoRequest(
        String nome,
        String codigo,
        List<Professor> listaProfessorIds
) {}
