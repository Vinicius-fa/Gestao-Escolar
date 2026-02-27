package com.senai.weg.service;

import com.senai.weg.dto.request.CursoRequest;
import com.senai.weg.dto.response.CursoResponse;
import com.senai.weg.dto.response.TurmaResponse;
import com.senai.weg.mapper.CursoMapper;
import com.senai.weg.mapper.TurmaMapper;
import com.senai.weg.model.Curso;
import com.senai.weg.model.Professor;
import com.senai.weg.repository.CursoRepository;
import com.senai.weg.repository.ProfessorRepository;
import com.senai.weg.repository.TurmaRepository;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CursoService {

    private final CursoRepository cursoRepository = new CursoRepository();
    private final ProfessorRepository professorRepository = new ProfessorRepository();

    public CursoResponse save(CursoRequest dto) throws SQLException {
        Curso curso = CursoMapper.toEntity(dto);
        Curso salvo = cursoRepository.save(curso);

        List<Professor> professores = new ArrayList<>();
        for (Professor professorId : dto.listaProfessorIds()) {
            Professor professor = professorRepository.findById(professorId.getId())
                    .orElseThrow(() -> new RuntimeException("Professor não encontrado com id: " + professorId));
            professores.add(professor);
        }
        salvo.setProfessores(professores);

        return CursoMapper.toResponse(salvo);
    }

    public CursoResponse findById(Long id) throws SQLException {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
        return CursoMapper.toResponse(curso);
    }

    public List<CursoResponse> findAll() throws SQLException {
        return cursoRepository.findAll()
                .stream()
                .map(CursoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CursoResponse update(Long id, CursoRequest dto) throws SQLException {
        cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
        Curso curso = CursoMapper.toEntity(dto);
        curso.setId(id);

        List<Professor> professores = new ArrayList<>();
        for (Professor professorId : dto.listaProfessorIds()) {
            Professor professor = professorRepository.findById(professorId.getId())
                    .orElseThrow(() -> new RuntimeException("Professor não encontrado com id: " + professorId));
            professores.add(professor);
        }
        curso.setProfessores(professores);

        Curso atualizado = cursoRepository.update(curso);
        return CursoMapper.toResponse(atualizado);
    }

    public void delete(Long id) throws SQLException {
        cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
        cursoRepository.delete(id);
    }

    public List<TurmaResponse> findTurmasByCursoId(Long id) throws SQLException {
        cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado com id: " + id));
        TurmaRepository turmaRepository = new TurmaRepository();
        return turmaRepository.findCursoById(id)
                .stream()
                .map(TurmaMapper::toResponse)
                .collect(Collectors.toList());
    }
}