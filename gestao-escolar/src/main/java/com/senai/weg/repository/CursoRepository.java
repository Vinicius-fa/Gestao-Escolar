package com.senai.weg.repository;

import com.senai.weg.model.Curso;
import com.senai.weg.utils.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CursoRepository {

    public Curso save(Curso curso) throws SQLException {
        String sql = "INSERT INTO curso (nome, codigo) VALUES (?, ?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getCodigo());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()) {
                curso.setId(rs.getLong(1));
            }
            return curso;
        }
    }

    public Optional<Curso> findById(Long id) throws SQLException {
        String sql = "SELECT id, nome, codigo FROM curso WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt =  conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                return Optional.of(mapRow(rs));
            }
            return Optional.empty();
        }
    }

    public List<Curso> findAll() throws SQLException {
        List<Curso> cursos = new ArrayList<>();

        String sql = "SELECT id, nome, codigo FROM curso";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                cursos.add(mapRow(rs));
            }
            return cursos;
        }
    }

    public Curso update(Curso curso) throws SQLException {
        String sql = "UPDATE cursto SET nome = ?, codigo = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, curso.getNome());
            stmt.setString(2, curso.getCodigo());
            stmt.setLong(3, curso.getId());
            stmt.executeUpdate();

            return curso;
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM curso WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Curso mapRow(ResultSet rs) throws SQLException {
        return new Curso(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("codigo"),
                new ArrayList<>()
        );
    }

    public List<Curso> findByProfessorId(Long professorId) throws SQLException{
        List<Curso> cursos = new ArrayList<>();
        String sql = "SELECT c.id, c.nome, c.codigo FROM curso c " +
                "INNER JOIN turma t ON t.curso_id = c.id " +
                "WHERE t.professor_id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, professorId);
            stmt.executeQuery();

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                cursos.add(mapRow(rs));
            }
            return cursos;
        }
    }
}