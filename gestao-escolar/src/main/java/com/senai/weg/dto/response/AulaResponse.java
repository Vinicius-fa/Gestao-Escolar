package com.senai.weg.dto.response;

import java.time.LocalDate;

public record AulaResponse(
        Long id,
        String nomeTurma,
        LocalDate dataHora,
        String assunto
) {}
