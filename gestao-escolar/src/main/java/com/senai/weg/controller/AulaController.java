package com.senai.weg.controller;

import com.senai.weg.dto.request.AulaRequest;
import com.senai.weg.dto.response.AulaResponse;
import com.senai.weg.service.AulaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/aulas")
public class AulaController {

    private final AulaService aulaService = new AulaService();

    @GetMapping
    public ResponseEntity<List<AulaResponse>> findAll() {
        try {
            return ResponseEntity.ok(aulaService.findAll());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AulaResponse> findById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(aulaService.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PostMapping
    public ResponseEntity<AulaResponse> save(@RequestBody AulaRequest dto) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(aulaService.save(dto));
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<AulaResponse> update(@PathVariable Long id, @RequestBody AulaRequest dto) {
        try {
            return ResponseEntity.ok(aulaService.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            aulaService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}