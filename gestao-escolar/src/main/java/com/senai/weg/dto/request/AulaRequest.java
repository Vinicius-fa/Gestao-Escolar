package com.senai.weg.dto.request;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AulaRequest(
        Long turmaId,
        LocalDateTime dataHora,
        String assunto
) {}
