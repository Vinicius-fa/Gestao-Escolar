package com.senai.weg.repository;

import com.senai.weg.model.Aluno;
import com.senai.weg.model.Aula;
import com.senai.weg.model.Nota;
import com.senai.weg.utils.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NotaRepository {

    public Nota save(Nota nota) throws SQLException {
        String sql = "INSERT INTO nota(aluno_id, aula_id, valor) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setLong(1, nota.getAluno().getId());
            stmt.setLong(2, nota.getAula().getId());
            stmt.setDouble(3, nota.getValor());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                nota.setId(rs.getLong(1));
            }
            return nota;
        }
    }

    public Optional<Nota> findById(Long id) throws SQLException {
        String sql = "SELECT n.id, n.valor, \" +\n" +
                "                     \"a.id AS aluno_id, a.nome AS aluno_nome, a.email AS aluno_email, a.matricula, a.data_nascimento, \" +\n" +
                "                     \"au.id AS aula_id, au.assunto, au.data_hora \" +\n" +
                "                     \"FROM nota n \" +\n" +
                "                     \"INNER JOIN aluno a ON a.id = n.aluno_id \" +\n" +
                "                     \"INNER JOIN aula au ON au.id = n.aula_id \" +\n" +
                "                     \"WHERE n.id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return  Optional.of(mapRow(rs));
            }
            return Optional.empty();
        }
    }

    public List<Nota> findAll() throws SQLException {
        List<Nota> notas =  new ArrayList<>();

        String sql = "SELECT n.id, n.valor, \" +\n" +
                "                     \"a.id AS aluno_id, a.nome AS aluno_nome, a.email AS aluno_email, a.matricula, a.data_nascimento, \" +\n" +
                "                     \"au.id AS aula_id, au.assunto, au.data_hora \" +\n" +
                "                     \"FROM nota n \" +\n" +
                "                     \"INNER JOIN aluno a ON a.id = n.aluno_id \" +\n" +
                "                     \"INNER JOIN aula au ON au.id = n.aula_id";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt =  conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                notas.add(mapRow(rs));
            }
            return notas;
        }
    }

    public List<Nota> findByAlunoId(Long id) throws SQLException {
        List<Nota> notas =  new ArrayList<>();

        String sql = "SELECT n.id, n.valor, \" +\n" +
                "                     \"a.id AS aluno_id, a.nome AS aluno_nome, a.email AS aluno_email, a.matricula, a.data_nascimento, \" +\n" +
                "                     \"au.id AS aula_id, au.assunto, au.data_hora \" +\n" +
                "                     \"FROM nota n \" +\n" +
                "                     \"INNER JOIN aluno a ON a.id = n.aluno_id \" +\n" +
                "                     \"INNER JOIN aula au ON au.id = n.aula_id \" +\n" +
                "                     \"WHERE n.aluno_id = ?";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                notas.add(mapRow(rs));
            }
            return notas;
        }
    }

    public Nota update(Nota nota) throws SQLException {
        String sql = "UPDATE nota SET aluno_id = ?, aula_id = ?, valor = ? WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1 , nota.getAluno().getId());
            stmt.setLong(2, nota.getAula().getId());
            stmt.setDouble(3, nota.getValor());
            stmt.setLong(4, nota.getId());
            stmt.executeUpdate();

            return nota;
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM nota WHERE id = ?";

        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    private Nota mapRow(ResultSet rs) throws SQLException {
        Aluno aluno = new Aluno(
                rs.getLong("aluno_id"),
                rs.getString("aluno_nome"),
                rs.getString("aluno_email"),
                rs.getString("aluno_matricula"),
                rs.getDate("data_nacimento").toLocalDate()
        );

        Aula aula = new Aula(
                rs.getLong("aula_id"),
                null,
                rs.getTimestamp("data_hora").toLocalDateTime(),
                rs.getString("assunto")
        );

        return new Nota(
                rs.getLong("id"),
                aluno,
                aula,
                rs.getDouble("valor")
        );
    }
}