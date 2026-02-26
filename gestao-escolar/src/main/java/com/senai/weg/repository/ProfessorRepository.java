package com.senai.weg.repository;

import com.senai.weg.model.Professor;
import com.senai.weg.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProfessorRepository {

    public Professor save(Professor professor) throws SQLException {
        String sql = "INSER INTO professor (nome, email, disciplina) VALUES (?, ?, ?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getDisciplina());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()) {
                professor.setId(rs.getLong(1));
            }
            return professor;
        }
    }

    public Optional<Professor> findById(Long id) throws SQLException {
        String sql = "SELECT nome, email, disciplina FROM professor WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                return Optional.of(mapRow(rs));
            }
            return Optional.empty();
        }
    }

    public List<Professor> findAll() throws SQLException {
        List<Professor> professores = new ArrayList<>();

        String sql = "SELECT id, nome, email, disciplina FROM professor";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                professores.add(mapRow(rs));
            }
            return professores;
        }
    }

    public Professor update(Professor professor) throws SQLException {
        String sql = "UPDATE professor SET nome = ?,  email = ?, disciplina = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getDisciplina());
            stmt.setLong(4, professor.getId());
            stmt.executeUpdate();

            return professor;
        }
    }

    public void delete (Long id) throws SQLException {
        String sql = "DELETE FROM professor WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    public Professor mapRow(ResultSet rs) throws SQLException {
        return new Professor(
                rs.getLong("id"),
                rs.getString("nome"),
                rs.getString("email"),
                rs.getString("disciplina")
        );
    }
}