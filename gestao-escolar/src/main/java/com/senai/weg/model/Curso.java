package com.senai.weg.model;

import java.util.List;

public class Curso {
    private Long id;
    private String nome;
    private String codigo;
    private List<Professor> professores;

    public Curso() {
    }

    public Curso(Long id, String nome, String codigo, List<Professor> professores) {
        this.id = id;
        this.nome = nome;
        this.codigo = codigo;
        this.professores = professores;
    }

    public Curso(String nome, String codigo, List<Professor> professores) {
        this.nome = nome;
        this.codigo = codigo;
        this.professores = professores;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public List<Professor> getProfessores() {
        return professores;
    }

    public void setProfessores(List<Professor> professores) {
        this.professores = professores;
    }
}
