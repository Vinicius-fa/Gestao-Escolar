package com.senai.weg.mapper;

import com.senai.weg.dto.request.NotaRequest;
import com.senai.weg.dto.response.NotaResponse;
import com.senai.weg.model.Nota;

public class NotaMapper {

    public static NotaResponse toResponse(Nota nota) {
        return new NotaResponse(
                nota.getId(),
                nota.getAluno().getNome(),
                nota.getAula().getAssunto(),
                nota.getValor()
        );
    }

    public static Nota toEntity(NotaRequest dto) {
        return new Nota(
                null,
                null,
                dto.valor()
        );
    }
}
