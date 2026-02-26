package com.senai.weg.dto.request;

import java.time.LocalDate;

public record AulaRequest(
        Long turmaId,
        LocalDate dataHora,
        String assunto
) {}
