package com.senai.weg.service;

import com.senai.weg.dto.request.NotaRequest;
import com.senai.weg.dto.response.NotaResponse;
import com.senai.weg.mapper.NotaMapper;
import com.senai.weg.model.Aluno;
import com.senai.weg.model.Aula;
import com.senai.weg.model.Nota;
import com.senai.weg.repository.AlunoRepository;
import com.senai.weg.repository.AulaRepository;
import com.senai.weg.repository.NotaRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class NotaService {

    private final NotaRepository notaRepository = new NotaRepository();
    private final AlunoRepository alunoRepository = new AlunoRepository();
    private final AulaRepository aulaRepository = new AulaRepository();

    public NotaResponse save(NotaRequest dto) throws SQLException {
        if (dto.valor() < 0 || dto.valor() > 10) {
            throw new RuntimeException("Nota deve ser entre 0 e 10");
        }

        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + dto.alunoId()));

        Aula aula = aulaRepository.findById(dto.aulaId())
                .orElseThrow(() -> new RuntimeException("Aula não encontrada com id: " + dto.aulaId()));

        Nota nota = NotaMapper.toEntity(dto);
        nota.setAluno(aluno);
        nota.setAula(aula);

        Nota salva = notaRepository.save(nota);
        return NotaMapper.toResponse(salva);
    }

    public NotaResponse findById(Long id) throws SQLException {
        Nota nota = notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada com id: " + id));
        return NotaMapper.toResponse(nota);
    }

    public List<NotaResponse> findAll() throws SQLException {
        return notaRepository.findAll()
                .stream()
                .map(NotaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public NotaResponse update(Long id, NotaRequest dto) throws SQLException {
        if (dto.valor() < 0 || dto.valor() > 10) {
            throw new RuntimeException("Nota deve ser entre 0 e 10");
        }

        notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada com id: " + id));

        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + dto.alunoId()));

        Aula aula = aulaRepository.findById(dto.aulaId())
                .orElseThrow(() -> new RuntimeException("Aula não encontrada com id: " + dto.aulaId()));

        Nota nota = NotaMapper.toEntity(dto);
        nota.setId(id);
        nota.setAluno(aluno);
        nota.setAula(aula);

        Nota atualizada = notaRepository.update(nota);
        return NotaMapper.toResponse(atualizada);
    }

    public void delete(Long id) throws SQLException {
        notaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nota não encontrada com id: " + id));
        notaRepository.delete(id);
    }

}