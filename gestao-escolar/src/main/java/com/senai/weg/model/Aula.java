package com.senai.weg.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Aula {
    private long id;
    private Turma turma;
    private LocalDateTime dataHora;
    private String assunto;

    public Aula() {
    }

    public Aula(long id, Turma turma, LocalDateTime dataHora, String assunto) {
        this.id = id;
        this.turma = turma;
        this.dataHora = dataHora;
        this.assunto = assunto;
    }

    public Aula(Turma turma, LocalDateTime dataHora, String assunto) {
        this.turma = turma;
        this.dataHora = dataHora;
        this.assunto = assunto;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getAssunto() {
        return assunto;
    }

    public void setAssunto(String assunto) {
        this.assunto = assunto;
    }
}
