package com.senai.weg.controller;

import com.senai.weg.dto.request.TurmaRequest;
import com.senai.weg.dto.response.AlunoResponse;
import com.senai.weg.dto.response.TurmaResponse;
import com.senai.weg.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService = new TurmaService();

    @GetMapping
    public ResponseEntity<List<TurmaResponse>> findAll() {
        try {
            return ResponseEntity.ok(turmaService.findAll());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponse> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(turmaService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<TurmaResponse> save(@RequestBody TurmaRequest dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(turmaService.save(dto));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaResponse> update(@PathVariable Long id, @RequestBody TurmaRequest dto) {
        try {
            return ResponseEntity.ok(turmaService.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            turmaService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}/alunos")
    public ResponseEntity<List<AlunoResponse>> findAlunosByTurmaId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(turmaService.findAlunosByTurmaId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}