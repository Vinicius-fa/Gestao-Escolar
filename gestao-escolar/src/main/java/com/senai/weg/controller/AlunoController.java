package com.senai.weg.controller;

import com.senai.weg.dto.request.AlunoRequest;
import com.senai.weg.dto.response.AlunoResponse;
import com.senai.weg.dto.response.NotaResponse;
import com.senai.weg.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService = new AlunoService();

    @GetMapping
    public ResponseEntity<List<AlunoResponse>> findAll() {
        try {
            return ResponseEntity.ok(alunoService.findAll());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponse> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(alunoService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<AlunoResponse> save(@RequestBody AlunoRequest dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(alunoService.save(dto));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponse> update(@PathVariable Long id, @RequestBody AlunoRequest dto) {
        try {
            return ResponseEntity.ok(alunoService.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            alunoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}/notas")
    public ResponseEntity<List<NotaResponse>> findNotasByAlunoId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(alunoService.findNotasByAluno(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}