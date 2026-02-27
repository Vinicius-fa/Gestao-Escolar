package com.senai.weg.controller;

import com.senai.weg.dto.request.CursoRequest;
import com.senai.weg.dto.response.CursoResponse;
import com.senai.weg.service.CursoService;
import com.senai.weg.dto.response.TurmaResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService = new CursoService();

    @GetMapping
    public ResponseEntity<List<CursoResponse>> findAll() {
        try {
            return ResponseEntity.ok(cursoService.findAll());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(cursoService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<CursoResponse> save(@RequestBody CursoRequest dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.save(dto));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoResponse> update(@PathVariable Long id, @RequestBody CursoRequest dto) {
        try {
            return ResponseEntity.ok(cursoService.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            cursoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}/turmas")
    public ResponseEntity<List<TurmaResponse>> findTurmasByCursoId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(cursoService.findTurmasByCursoId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}