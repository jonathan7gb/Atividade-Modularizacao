package org.system.service;

import org.system.infrastructure.repository.EmprestimoRepository;
import org.system.infrastructure.repository.LivroRepository;
import org.system.model.Emprestimo;
import org.system.model.Livro;
import org.system.view.BibliotecaView;

import java.sql.SQLException;
import java.util.List;

public class EmprestimoService {

    EmprestimoRepository emprestimoRepository = new EmprestimoRepository();
    LivroRepository livroRepository = new LivroRepository();

    public void cadastrarEmprestimo(Emprestimo emprestimo){
        try{
            emprestimoRepository.inserirEmprestimo(emprestimo);
            livroRepository.alterarStatusLivro(emprestimo.getLivroID(), 0);
            System.out.println("\n|| --- Emprestimo cadastrado com sucesso! ----\n");
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
