package com.senai.weg.mapper;

import com.senai.weg.dto.request.CursoRequest;
import com.senai.weg.dto.response.CursoResponse;
import com.senai.weg.model.Curso;
import com.senai.weg.model.Professor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CursoMapper {

    public static CursoResponse toResponse(Curso curso) {
        List<String> nomesProfessores = curso.getProfessores()
                .stream()
                .map(Professor::getNome)
                .collect(Collectors.toList());

        return new CursoResponse(
                curso.getId(),
                curso.getNome(),
                curso.getCodigo(),
                nomesProfessores
        );
    }

    public static Curso toEntity(CursoRequest dto) {
        return new Curso(
                dto.nome(),
                dto.codigo(),
                new ArrayList<>()
        );
    }
}
