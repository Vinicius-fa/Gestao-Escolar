package com.senai.weg.mapper;

import com.senai.weg.dto.request.TurmaRequest;
import com.senai.weg.dto.response.TurmaResponse;
import com.senai.weg.model.Aluno;
import com.senai.weg.model.Turma;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TurmaMapper {

    public static TurmaResponse toResponse(Turma turma) {
        List<String> nomesAlunos = turma.getAlunos()
                .stream()
                .map(Aluno::getNome)
                .collect(Collectors.toList());

        return new TurmaResponse(
                turma.getId(),
                turma.getNome(),
                turma.getCurso().getNome(),
                turma.getProfessor().getNome(),
                nomesAlunos
        );
    }

    public static Turma toEntity(TurmaRequest dto) {
        return new Turma(
                dto.nome(),
                null,
                null,
                new ArrayList<>()
        );
    }
}
