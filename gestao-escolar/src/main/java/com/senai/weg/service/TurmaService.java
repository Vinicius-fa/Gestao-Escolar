package com.senai.weg.service;

import com.senai.weg.dto.request.TurmaRequest;
import com.senai.weg.dto.response.AlunoResponse;
import com.senai.weg.dto.response.TurmaResponse;
import com.senai.weg.mapper.AlunoMapper;
import com.senai.weg.mapper.TurmaMapper;
import com.senai.weg.model.Aluno;
import com.senai.weg.model.Curso;
import com.senai.weg.model.Professor;
import com.senai.weg.model.Turma;
import com.senai.weg.repository.AlunoRepository;
import com.senai.weg.repository.CursoRepository;
import com.senai.weg.repository.ProfessorRepository;
import com.senai.weg.repository.TurmaRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TurmaService {

    private final TurmaRepository turmaRepository = new TurmaRepository();
    private final AlunoRepository alunoRepository = new AlunoRepository();
    private final CursoRepository cursoRepository = new CursoRepository();
    private final ProfessorRepository professorRepository = new ProfessorRepository();

    public TurmaResponse save(TurmaRequest dto) throws SQLException {
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + dto.cursoId()));

        Professor professor = professorRepository.findById(dto.professorId())
                .orElseThrow(() -> new RuntimeException("Professor não encontrado com id: " + dto.professorId()));

        Turma turma = TurmaMapper.toEntity(dto);
        turma.setCurso(curso);
        turma.setProfessor(professor);

        List<Aluno> alunos = new ArrayList<>();
        for (Aluno alunoId : dto.listaAlunoIds()) {
            Aluno aluno = alunoRepository.findById(alunoId.getId())
                    .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + alunoId));
            alunos.add(aluno);
        }
        turma.setAlunos(alunos);

        Turma salva = turmaRepository.save(turma);
        return TurmaMapper.toResponse(salva);
    }

    public TurmaResponse findById(Long id) throws SQLException {
        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + id));
        turma.setAlunos(turmaRepository.findAlunosByTurmaId(id));
        return TurmaMapper.toResponse(turma);
    }

    public List<TurmaResponse> findAll() throws SQLException {
        List<Turma> turmas = turmaRepository.findAll();
        for (Turma turma : turmas) {
            turma.setAlunos(turmaRepository.findAlunosByTurmaId(turma.getId()));
        }
        return turmas.stream()
                .map(TurmaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public TurmaResponse update(Long id, TurmaRequest dto) throws SQLException {
        turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + id));

        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + dto.cursoId()));

        Professor professor = professorRepository.findById(dto.professorId())
                .orElseThrow(() -> new RuntimeException("Professor não encontrado com id: " + dto.professorId()));

        Turma turma = TurmaMapper.toEntity(dto);
        turma.setId(id);
        turma.setCurso(curso);
        turma.setProfessor(professor);

        List<Aluno> alunos = new ArrayList<>();
        for (Aluno alunoId : dto.listaAlunoIds()) {
            Aluno aluno = alunoRepository.findById(alunoId.getId())
                    .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + alunoId));
            alunos.add(aluno);
        }
        turma.setAlunos(alunos);

        Turma atualizada = turmaRepository.update(turma);
        return TurmaMapper.toResponse(atualizada);
    }

    public void delete(Long id) throws SQLException {
        turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + id));
        turmaRepository.delete(id);
    }

    public List<AlunoResponse> findAlunosByTurmaId(Long id) throws SQLException {
        turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + id));
        return turmaRepository.findAlunosByTurmaId(id)
                .stream()
                .map(AlunoMapper::toResponse)
                .collect(Collectors.toList());
    }
}