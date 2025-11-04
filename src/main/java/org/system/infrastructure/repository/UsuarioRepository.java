package org.system.infrastructure.repository;

import org.system.infrastructure.ConexaoDatabase;
import org.system.model.Usuario;
import org.system.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {

    public void inserirUsuario(Usuario usuario) throws SQLException {
        String sql = """
                INSERT INTO usuarios (nome, email)  VALUES (?, ?)
                """;

        try(Connection conectar = ConexaoDatabase.conectar();
            PreparedStatement stmt = conectar.prepareStatement(sql)) {
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.executeUpdate();
        }
    }

    public List<Usuario> listaUsuarios() throws SQLException{
        List<Usuario> usuarios = new ArrayList<>();
        String sql = """
                SELECT id, nome, email FROM usuarios
                """;

        try(Connection conn = ConexaoDatabase.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");
                usuarios.add(new Usuario(id, nome, email));
            }
        }
        return usuarios;
    }
}
