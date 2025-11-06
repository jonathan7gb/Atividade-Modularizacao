package org.system.infrastructure.repository;

import org.system.infrastructure.ConexaoDatabase;
import org.system.model.Emprestimo;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EmprestimoRepository {

    public void inserirEmprestimo(Emprestimo emprestimo) throws SQLException {
        String sql = """
                INSERT INTO emprestimos (livro_id, usuario_id, data_emprestimo)
                VALUES (?, ?, ?)
                """;

        try(Connection connection = ConexaoDatabase.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1, emprestimo.getLivroID());
            stmt.setInt(2, emprestimo.getUsuarioID());
            stmt.setDate(3, Date.valueOf(emprestimo.getDataEmprestimo()));
            stmt.executeUpdate();
        }
    }

    public Map<Integer, String> listarEmprestimos() throws SQLException {
        Map<Integer, String> emprestimos = new ConcurrentHashMap<>();
        String sql = """
                SELECT e.id id, l.titulo titulo, u.nome nome, e.data_emprestimo data_emprestimo
                FROM emprestimos e
                JOIN livros l ON e.livro_id = l.id 
                JOIN usuarios u ON e.usuario_id = u.id 
                WHERE e.data_devolucao IS NULL
                """;
        try(Connection connection = ConexaoDatabase.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while (rs.next()) {
                int idEmprestimo =  rs.getInt("id");
                String titulo = rs.getString("titulo");
                String nome = rs.getString("nome");
                LocalDate data_emprestimo = rs.getDate("data_emprestimo").toLocalDate();
                emprestimos.put(idEmprestimo, "|| [" + idEmprestimo+"] Livro: "+ titulo + "\n||" + nome + " - " + data_emprestimo);
            }
        }
        return emprestimos;
    }

    public Map<Integer, String> listarTodosEmprestimos() throws SQLException {
        Map<Integer, String> emprestimos = new ConcurrentHashMap<>();
        String sql = """
                SELECT e.id id, l.titulo titulo, u.nome nome, e.data_emprestimo data_emprestimo
                FROM emprestimos e
                JOIN livros l ON e.livro_id = l.id 
                JOIN usuarios u ON e.usuario_id = u.id 
                """;
        try(Connection connection = ConexaoDatabase.conectar();
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
            while (rs.next()) {
                int idEmprestimo =  rs.getInt("id");
                String titulo = rs.getString("titulo");
                String nome = rs.getString("nome");
                LocalDate data_emprestimo = rs.getDate("data_emprestimo").toLocalDate();
                emprestimos.put(idEmprestimo, "|| [" + idEmprestimo+"] Livro: "+ titulo + "\n|| " + nome + " - " + data_emprestimo);
            }
        }
        return emprestimos;
    }
}
