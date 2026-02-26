package com.senai.weg.repository;

import com.senai.weg.model.Aula;
import com.senai.weg.model.Turma;
import com.senai.weg.utils.Conexao;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AulaRepository {

    public Aula save(Aula aula) throws SQLException {
        String sql = "INSERT INTO aula(turma_id, data_hora, assunto) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, aula.getTurma().getId());
            stmt.setTimestamp(2, Timestamp.valueOf(aula.getDataHora()));
            stmt.setString(3, aula.getAssunto());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                aula.setId(rs.getLong(1));
            }
            return aula;
        }
    }

    public Optional<Aula> findById(Long id) throws SQLException {
        String sql = "SELECT a.id, a.data_hora, a.assunto, \" +\n" +
                "                     \"t.id AS turma_id, t.nome AS turma_nome \" +\n" +
                "                     \"FROM aula a \" +\n" +
                "                     \"INNER JOIN turma t ON t.id = a.turma_id \" +\n" +
                "                     \"WHERE a.id = ?";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()) {
                return Optional.of(mapRow(rs));
            }
            return Optional.empty();
        }
    }

    public List<Aula> findAll() throws SQLException {
        List<Aula> aulas = new ArrayList<>();

        String sql = "SELECT a.id, a.data_hora, a.assunto, \" +\n" +
                "                     \"t.id AS turma_id, t.nome AS turma_nome \" +\n" +
                "                     \"FROM aula a \" +\n" +
                "                     \"INNER JOIN turma t ON t.id = a.turma_id";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                aulas.add(mapRow(rs));
            }
            return aulas;
        }
    }

    public Aula update(Aula aula) throws SQLException {
        String sql = "UPDATE aula SET turma_id = ?, data_hora = ?, assunto = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, aula.getTurma().getId());
            stmt.setTimestamp(2, Timestamp.valueOf(aula.getDataHora()));
            stmt.setString(3, aula.getAssunto());
            stmt.setLong(4, aula.getId());
            stmt.executeUpdate();

            return aula;
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM aula WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt =  conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Aula mapRow(ResultSet rs) throws SQLException {
        Turma turma = new Turma(
                rs.getLong("turma_id"),
                rs.getString("turma_nome"),
                null,
                null,
                new ArrayList<>()
        );

        return new Aula(
                rs.getLong("id"),
                turma,
                rs.getTimestamp("data_hora").toLocalDateTime(),
                rs.getString("assunto")
        );
    }
}