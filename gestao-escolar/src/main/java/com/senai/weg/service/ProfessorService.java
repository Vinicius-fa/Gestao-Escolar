package com.senai.weg.service;

import com.senai.weg.dto.request.ProfessorRequest;
import com.senai.weg.dto.response.ProfessorResponse;
import com.senai.weg.mapper.ProfessorMapper;
import com.senai.weg.model.Professor;
import com.senai.weg.repository.ProfessorRepository;

import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

public class ProfessorService {

    private final ProfessorRepository repository = new ProfessorRepository();

    public ProfessorResponse save(ProfessorRequest dto) throws SQLException {
        Professor professor = ProfessorMapper.toEntity(dto);
        Professor salvo = repository.save(professor);
        return ProfessorMapper.toResponse(salvo);
    }

    public ProfessorResponse findById(Long id) throws SQLException {
        Professor professor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não foi encontrado com o id: " + id));
        return ProfessorMapper.toResponse(professor);
    }

    public List<ProfessorResponse> findAll() throws SQLException {
        return repository.findAll()
                .stream()
                .map(ProfessorMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ProfessorResponse update(Long id, ProfessorRequest dto) throws SQLException {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não foi encontrado com o id: " + id));
        Professor professor = ProfessorMapper.toEntity(dto);
        professor.setId(id);
        Professor atualizado = repository.update(professor);
        return ProfessorMapper.toResponse(atualizado);
    }

    public void delete(Long id) throws SQLException {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não foi encontrado com o id: " + id));
        repository.delete(id);
    }
}
