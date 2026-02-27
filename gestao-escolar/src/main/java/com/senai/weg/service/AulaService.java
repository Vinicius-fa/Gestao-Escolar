package com.senai.weg.service;

import com.senai.weg.dto.request.AulaRequest;
import com.senai.weg.dto.response.AulaResponse;
import com.senai.weg.mapper.AulaMapper;
import com.senai.weg.model.Aula;
import com.senai.weg.model.Turma;
import com.senai.weg.repository.AulaRepository;
import com.senai.weg.repository.TurmaRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class AulaService {

    private final AulaRepository aulaRepository = new AulaRepository();
    private final TurmaRepository turmaRepository = new TurmaRepository();

    public AulaResponse save(AulaRequest dto) throws SQLException {
        Turma turma = turmaRepository.findById(dto.turmaId())
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + dto.turmaId()));

        Aula aula = AulaMapper.toEntity(dto);
        aula.setTurma(turma);

        Aula salva = aulaRepository.save(aula);
        return AulaMapper.toResponse(salva);
    }

    public AulaResponse findById(Long id) throws SQLException {
        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada com id: " + id));
        return AulaMapper.toResponse(aula);
    }

    public List<AulaResponse> findAll() throws SQLException {
        return aulaRepository.findAll()
                .stream()
                .map(AulaMapper::toResponse)
                .collect(Collectors.toList());
    }

    public AulaResponse update(Long id, AulaRequest dto) throws SQLException {
        aulaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada com id: " + id));

        Turma turma = turmaRepository.findById(dto.turmaId())
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com id: " + dto.turmaId()));

        Aula aula = AulaMapper.toEntity(dto);
        aula.setId(id);
        aula.setTurma(turma);

        Aula atualizada = aulaRepository.update(aula);
        return AulaMapper.toResponse(atualizada);
    }

    public void delete(Long id) throws SQLException {
        aulaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada com id: " + id));
        aulaRepository.delete(id);
    }
}