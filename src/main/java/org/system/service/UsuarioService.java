package org.system.service;

import org.system.infrastructure.repository.UsuarioRepository;
import org.system.model.Usuario;

import java.sql.SQLException;

public class UsuarioService {

    UsuarioRepository usuarioRepository = new UsuarioRepository();

    public void cadastrarUsuario(Usuario usuario) {
        try{
            usuarioRepository.inserirUsuario(usuario);
            System.out.println("\n|| -- Usuario cadastrado com sucesso! -- ||\n");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
