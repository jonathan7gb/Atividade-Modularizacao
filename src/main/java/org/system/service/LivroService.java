package org.system.service;

import org.system.infrastructure.repository.LivroRepository;
import org.system.model.Livro;
import org.system.view.BibliotecaView;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class LivroService {

    LivroRepository livroRepository = new LivroRepository();

    public void cadastrarLivro(Livro livro) {
        try{
            livroRepository.inserirLivro(livro);
            System.out.println("\n|| -- Livro cadastrado com sucesso! -- ||\n");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void devolverLivro(int idEmprestimo, LocalDate dataDevolucao) {
        try{
            livroRepository.devolverEmprestimo(dataDevolucao, idEmprestimo);
            int idLivro = livroRepository.devolverLivro(idEmprestimo);
            livroRepository.alterarStatusLivro(idLivro, 1);
            System.out.println("\n|| --- DEVOLUÇÃO FEITA COM SUCESSO ----\n");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void consultarLivros() {
        try{
            List<Livro> livros = livroRepository.listarTodosLivros();
            BibliotecaView bibliotecaView = new BibliotecaView();
            bibliotecaView.consultarLivros(livros);
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
