package org.system.infrastructure.repository;

import org.system.infrastructure.ConexaoDatabase;
import org.system.model.Livro;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LivroRepository {

    public void inserirLivro(Livro livro) throws SQLException {
        String sql = """
                INSERT INTO livros (titulo, autor, ano)  VALUES (?, ?, ?)
                """;

        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql)) {
            stmt.setString(1, livro.getTitulo());
            stmt.setString(2, livro.getAutor());
            stmt.setInt(3, livro.getAnoPublicacao());
            stmt.executeUpdate();
        }
    }

    public List<Livro> listarLivros() throws SQLException {
        List<Livro> livros = new ArrayList<>();
        String sql = """
                SELECT id, titulo, ano FROM livros WHERE disponivel = 1;
        """;

        try(Connection conectar = ConexaoDatabase.conectar();
        PreparedStatement stmt = conectar.prepareStatement(sql);){
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                int anoPublicacao = rs.getInt("ano");
                Livro livro = new Livro(id, titulo, anoPublicacao);
                livros.add(livro);
            }
        }
        return livros;
    }

    public void alterarStatusLivro(int idLivro, int status) throws SQLException {
        String sql = """
                UPDATE livros
                SET disponivel = ?
                WHERE id = ?;
        """;

        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql);){
                stmt.setInt(1, status);
                stmt.setInt(2, idLivro);
                stmt.executeUpdate();
        }
    }

    public void devolverEmprestimo(LocalDate dataDevolucao, int idEmprestimo) throws SQLException {
        String sql = """
                UPDATE emprestimos
                SET data_devolucao = ?
                WHERE id = ?;
        """;

        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql);){
            stmt.setDate(1, Date.valueOf(dataDevolucao));
            stmt.setInt(2, idEmprestimo);
            stmt.executeUpdate();
        }
    }

    public int devolverLivro(int idEmprestimo) throws SQLException {
        String sql = """
                SELECT l.id
                FROM emprestimos e
                JOIN livros l ON  e.livro_id = l.id
                WHERE e.id = ?;
        """;
        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql)){
            stmt.setInt(1, idEmprestimo);
            ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    return rs.getInt("id");
                }
        }
        return 0;
    }

    public List<Livro> listarTodosLivros() throws SQLException {
        List<Livro> livros = new ArrayList<>();
        String sql = """
                SELECT id, titulo, ano FROM livros;
        """;

        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql);){
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String titulo = rs.getString("titulo");
                int anoPublicacao = rs.getInt("ano");
                Livro livro = new Livro(id, titulo, anoPublicacao);
                livros.add(livro);
            }
        }
        return livros;
    }
}
