package com.senai.weg.service;

import com.senai.weg.dto.request.AlunoRequest;
import com.senai.weg.dto.response.AlunoResponse;
import com.senai.weg.dto.response.NotaResponse;
import com.senai.weg.mapper.AlunoMapper;
import com.senai.weg.mapper.NotaMapper;
import com.senai.weg.model.Aluno;
import com.senai.weg.repository.AlunoRepository;
import com.senai.weg.repository.NotaRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

public class AlunoService {

    private final AlunoRepository repository = new AlunoRepository();

    public AlunoResponse save(AlunoRequest dto) throws SQLException {
        Aluno aluno = AlunoMapper.toEntity(dto);
        Aluno salvo = repository.save(aluno);
        return AlunoMapper.toResponse(salvo);
    }

    public AlunoResponse findById(Long id) throws SQLException {
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + id));
        return AlunoMapper.toResponse(aluno);
    }

    public List<AlunoResponse> findAll() throws SQLException {
        return repository.findAll()
                .stream()
                .map(AlunoMapper::toResponse)
                .collect(toList());
    }

    public AlunoResponse update(Long id, AlunoRequest dto) throws SQLException {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + id));
        Aluno aluno = AlunoMapper.toEntity(dto);
        aluno.setId(id);
        Aluno atualizado = repository.update(aluno);
        return AlunoMapper.toResponse(atualizado);
    }

    public void delete(Long id) throws SQLException {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + id));
        repository.delete(id);
    }

    public List<NotaResponse> findNotasByAluno(Long id) throws SQLException {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com id: " + id));
        NotaRepository  notaRepository = new NotaRepository();
        return notaRepository.findByAlunoId(id)
                .stream()
                .map(NotaMapper::toResponse)
                .collect(Collectors.toList());
    }
}
