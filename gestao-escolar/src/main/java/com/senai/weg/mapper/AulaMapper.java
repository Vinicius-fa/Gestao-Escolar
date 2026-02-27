package com.senai.weg.mapper;

import com.senai.weg.dto.request.AulaRequest;
import com.senai.weg.dto.response.AulaResponse;
import com.senai.weg.model.Aula;

public class AulaMapper {

    public static AulaResponse toResponse(Aula aula) {
        return new AulaResponse(
                aula.getId(),
                aula.getTurma().getNome(),
                aula.getDataHora(),
                aula.getAssunto()
        );
    }

    public static Aula toEntity(AulaRequest dto) {
        return new Aula(
                null,
                dto.dataHora(),
                dto.assunto()
        );
    }
}
