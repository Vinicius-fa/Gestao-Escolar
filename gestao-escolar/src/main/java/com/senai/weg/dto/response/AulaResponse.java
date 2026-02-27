package com.senai.weg.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AulaResponse(
        Long id,
        String nomeTurma,
        LocalDateTime dataHora,
        String assunto
) {}
