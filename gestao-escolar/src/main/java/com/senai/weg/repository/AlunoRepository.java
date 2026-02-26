package com.senai.weg.repository;

import com.senai.weg.model.Aluno;
import com.senai.weg.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class AlunoRepository {

    public Aluno save(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO aluno (nome, email, matricula, data_nascimento) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql,Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getMatricula());
            stmt.setDate(4, Date.valueOf(aluno.getDataNascimento()));
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()) {
                aluno.setId(rs.getLong(1));
            }
            return aluno;
        }
    }

    public Optional<Aluno> findById(Long id) throws SQLException {
        String sql = "SELECT id, nome, email, matricula, data_nascimento FROM aluno WHERE id = ?";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
            return Optional.empty();
        }
    }

    public List<Aluno> findAll() throws SQLException {
        List<Aluno> alunos = new ArrayList<>();

        String sql = "SELECT id, nome, email, matricula, data_nascimento FROM aluno";

        try(Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                alunos.add(mapRow(rs));
            }
            return alunos;
        }
    }

    public Aluno update(Aluno aluno) throws SQLException {
        String sql = "UPDATE aluno SET nome = ?, email = ?, matricula = ?, data_nascimento = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getMatricula());
            stmt.setDate(4, Date.valueOf(aluno.getDataNascimento()));
            stmt.setLong(5, aluno.getId());
            stmt.executeUpdate();

            return aluno;
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM aluno WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Aluno mapRow(ResultSet rs) throws SQLException {
        return new Aluno (
            rs.getLong("id"),
            rs.getString("nome"),
            rs.getString("email"),
            rs.getString("matricula"),
            rs.getDate("data_nascimento").toLocalDate()
        );
    }
}