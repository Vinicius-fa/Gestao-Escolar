package com.senai.weg.controller;

import com.senai.weg.dto.request.NotaRequest;
import com.senai.weg.dto.response.NotaResponse;
import com.senai.weg.service.NotaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/notas")
public class NotaController {

    private final NotaService notaService = new NotaService();

    @GetMapping
    public ResponseEntity<List<NotaResponse>> findAll() {
        try {
            return ResponseEntity.ok(notaService.findAll());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaResponse> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(notaService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<NotaResponse> save(@RequestBody NotaRequest dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(notaService.save(dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotaResponse> update(@PathVariable Long id, @RequestBody NotaRequest dto) {
        try {
            return ResponseEntity.ok(notaService.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            notaService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}