package com.senai.weg.repository;

import com.senai.weg.model.Aluno;
import com.senai.weg.model.Curso;
import com.senai.weg.model.Professor;
import com.senai.weg.model.Turma;
import com.senai.weg.utils.Conexao;
import org.springframework.core.convert.support.ConvertingPropertyEditorAdapter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TurmaRepository {

    public Turma save(Turma turma) throws SQLException {
        String sql = "INSERT INTO turma (nome, curso_id, professor_id) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, turma.getNome());
            stmt.setLong(2, turma.getCurso().getId());
            stmt.setLong(3, turma.getProfessor().getId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()) {
                turma.setId(rs.getLong(1));
            }
            return turma;
        }
    }

    public Optional<Turma> findById(Long id) throws SQLException {
        String sql = "SELECT t.id, t.nome, c.id AS curso_id, c.nome AS curso_nome, c.codigo, " +
                "p.id AS professor_id, p.nome AS professor_nome, p.email AS professor_email, p.disciplina " +
                "FROM turma t " +
                "INNER JOIN curso c ON c.id = t.curso_id " +
                "INNER JOIN professor p ON p.id = t.professor_id " +
                "WHERE t.id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapRow(rs));
            }
            return Optional.empty();

        }
    }

    public List<Turma> findAll() throws SQLException {
        List<Turma> turmas = new ArrayList<>();

        String sql = "SELECT t.id, t.nome, c.id AS curso_id, c.nome AS curso_nome, c.codigo, \" +\n" +
                "                     \"p.id AS professor_id, p.nome AS professor_nome, p.email AS professor_email, p.disciplina \" +\n" +
                "                     \"FROM turma t \" +\n" +
                "                     \"INNER JOIN curso c ON c.id = t.curso_id \" +\n" +
                "                     \"INNER JOIN professor p ON p.id = t.professor_id";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt =  conn.prepareStatement(sql)){

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                turmas.add(mapRow(rs));
            }
            return turmas;
        }
    }

    public Turma update(Turma turma) throws SQLException {
        String sql = "UPDATE turma SET nome = ?, curso_id = ?, professor_id = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, turma.getNome());
            stmt.setLong(2, turma.getCurso().getId());
            stmt.setLong(3, turma.getProfessor().getId());
            stmt.setLong(4, turma.getId());
            stmt.executeUpdate();

            return turma;
        }
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM turma WHERE id = ?";

        try(Connection conn =  Conexao.conectar();
        PreparedStatement stmt =  conn.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Aluno> findAlunosByTurmaId(Long turmaId) throws SQLException {
        List<Aluno> alunos = new ArrayList<>();

        String sql = "SELECT a.id, a.nome, a.email, a.matricula, a.data_nascimento \" +\n" +
                "                     \"FROM aluno a \" +\n" +
                "                     \"INNER JOIN turma_aluno ta ON ta.aluno_id = a.id \" +\n" +
                "                     \"WHERE ta.turma_id = ?";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, turmaId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                alunos.add(new Aluno(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("matricula"),
                        rs.getDate("data_nascimetno").toLocalDate()
                ));
            }
            return alunos;
        }
    }

    public List<Turma> findCursoById(Long cursoId) throws SQLException {
        List<Turma> turmas = new ArrayList<>();

        String sql = "SELECT t.id, t.nome, c.id AS curso_id, c.nome AS curso_nome, c.codigo, " +
                "p.id AS professor_id, p.nome AS professor_nome, p.email AS professor_email, p.disciplina " +
                "FROM turma t " +
                "INNER JOIN curso c ON c.id = t.curso_id " +
                "INNER JOIN professor p ON p.id = t.professor_id " +
                "WHERE t.curso_id = ?";

        try (Connection conn =  Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, cursoId);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                turmas.add(mapRow(rs));
            }
            return turmas;
        }
    }



    private Turma mapRow(ResultSet rs) throws SQLException {
        Curso curso = new Curso(
                rs.getLong("curso_id"),
                rs.getString("curso_nome"),
                rs.getString("curso_codigo"),
                new ArrayList<>()
        );

        Professor professor = new Professor(
                rs.getLong("professor_id"),
                rs.getString("professor_nome"),
                rs.getString("professor_email"),
                rs.getString("professor_disciplina")
        );

        return new Turma(
                rs.getLong("id"),
                rs.getString("nome"),
                curso,
                professor,
                new ArrayList<>()
        );
    }
}