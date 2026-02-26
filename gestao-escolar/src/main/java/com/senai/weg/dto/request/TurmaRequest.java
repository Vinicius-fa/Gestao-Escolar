package com.senai.weg.dto.request;

import com.senai.weg.model.Aluno;
import com.senai.weg.model.Curso;

import java.util.List;

public record TurmaRequest(
        String nome,
        Long cursoId,
        Long professorId,
        List<Aluno> listaAlunoIds
) {}
