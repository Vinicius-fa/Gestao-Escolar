package com.senai.weg.mapper;

import com.senai.weg.dto.request.ProfessorRequest;
import com.senai.weg.dto.response.ProfessorResponse;
import com.senai.weg.model.Professor;

public class ProfessorMapper {

    public static ProfessorResponse toResponse(Professor professor) {
        return new ProfessorResponse(
                professor.getId(),
                professor.getNome(),
                professor.getEmail(),
                professor.getDisciplina()
        );
    }

    public static Professor toEntity(ProfessorRequest dto) {
        return new Professor(
                dto.nome(),
                dto.email(),
                dto.disciplina()
        );
    }
}
