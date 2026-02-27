package com.senai.weg.dto.response;

import com.senai.weg.model.Aluno;

import java.util.List;

public record TurmaResponse(
        Long id,
        String nome,
        String nomeCurso,
        String nomeProfessor,
        List<String> listaAlunos
) {}
