package com.senai.weg.model;

import java.util.List;

public class Turma {
    private Long id;
    private String nome;
    private Curso curso;
    private Professor professor;
    private List<Aluno> alunos;

    public Turma() {
    }

    public Turma(Long id, String nome, Curso curso, Professor professor, List<Aluno> alunos) {
        this.id = id;
        this.nome = nome;
        this.curso = curso;
        this.professor = professor;
        this.alunos = alunos;
    }

    public Turma(String nome, Curso curso, Professor professor, List<Aluno> alunos) {
        this.nome = nome;
        this.curso = curso;
        this.professor = professor;
        this.alunos = alunos;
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

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(List<Aluno> alunos) {
        this.alunos = alunos;
    }
}
