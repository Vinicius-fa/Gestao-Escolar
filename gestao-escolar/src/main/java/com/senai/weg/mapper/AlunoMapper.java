package com.senai.weg.mapper;

import com.senai.weg.dto.request.AlunoRequest;
import com.senai.weg.dto.response.AlunoResponse;
import com.senai.weg.model.Aluno;

public class AlunoMapper {

    public static AlunoResponse toResponse(Aluno aluno) {
        return new AlunoResponse(
            aluno.getId(),
            aluno.getNome(),
            aluno.getEmail(),
            aluno.getMatricula(),
            aluno.getDataNascimento()
        );
    }

    public static Aluno toEntity(AlunoRequest dto) {
        return new Aluno(
                dto.nome(),
                dto.email(),
                dto.matricula(),
                dto.dataNascimento()
        );
    }
}
