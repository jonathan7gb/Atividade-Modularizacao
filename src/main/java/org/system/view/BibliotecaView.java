package org.system.view;

import org.system.infrastructure.repository.EmprestimoRepository;
import org.system.infrastructure.repository.LivroRepository;
import org.system.infrastructure.repository.UsuarioRepository;
import org.system.model.Emprestimo;
import org.system.model.Livro;
import org.system.model.Usuario;
import org.system.service.EmprestimoService;
import org.system.service.LivroService;
import org.system.service.UsuarioService;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BibliotecaView {

    Scanner sc = new Scanner(System.in);
    LivroService livroService = new LivroService();
    UsuarioService usuarioService = new UsuarioService();
    EmprestimoService empService = new EmprestimoService();
    LivroRepository  livroRepository = new LivroRepository();
    UsuarioRepository usuarioRepository = new UsuarioRepository();
    EmprestimoRepository emprestimoRepository = new EmprestimoRepository();

    public void mostrarMenu(){
        while(true){
            System.out.println(
                    """
                    || ----- BIBLIOTECA ----- 
                    || 1 - CADASTRAR LIVRO
                    || 2 - CADASTRAR EMPRÉSTIMO
                    || 3 - CADASTRAR USUÁRIO
                    || 4 - DEVOLVER LIVRO
                    || 5 - CONSULTAR
                    || 0 - SAIR DO SISTEMA"""
            );
            int opcao = capturarOpcao("|| Sua escolha: ", sc);

            switch (opcao) {
                case 1 -> cadastrarLivro();
                case 2 -> cadastrarEmprestimo();
                case 3 -> cadastrarUsuario();
                case 4 -> devolverLivro();
                case 5 -> {
                    System.out.println("\n|| ------ CONSULTAR ------- ||");
                    System.out.println("|| 1 - CONSULTAR LIVROS");
                    System.out.println("|| 2 - CONSULTAR EMPRÉSTIMOS");
                    int opcao2 = capturarOpcao("|| Sua escolha: ", sc);
                    switch (opcao2) {
                        case 1 -> livroService.consultarLivros();
                        case 2 -> empService.consultarEmprestimos();
                        default -> {
                            System.out.println("\n|| [ERRO] -> OPÇÃO INVÁLIDA\n");
                        }
                    }
                }
                default -> {
                    System.out.println("\n|| [ERRO] -> OPÇÃO INVÁLIDA\n");
                }
                case 0 -> {
                    System.out.println("\n|| [INFO] -> SAINDO DO SISTEMA\n");
                    return;
                }
                }
        }
    }

    public int capturarOpcao(String mensagem, Scanner sc){
        int leitura = -1;
        do {
            System.out.print(mensagem);
            String leituraStr = sc.nextLine();
            try {
                leitura = Integer.parseInt(leituraStr);
                break;
            } catch (NumberFormatException e) {
                System.out.println("|| [ERRO] -> Insira um inteiro válido!");
                continue;
            }
        } while (true);
        return leitura;
    }

    public void cadastrarLivro(){
        System.out.println("\n|| ------- CADASTRAR LIVRO -------");
        System.out.print("|| Insira o título do livro: ");
        String titulo = sc.nextLine();

        System.out.print("|| Insira o autor do livro: ");
        String autor = sc.nextLine();

        int anoPublicacao = capturarOpcao("|| Insira o ano de publicação do livro: ", sc);

       var livro = new Livro(titulo, autor, anoPublicacao);
       livroService.cadastrarLivro(livro);
    }

    public void listarLivros(List<Livro> livros){
        for(Livro livro : livros){
            System.out.println("|| ["+ livro.getId() + "] " + livro.getTitulo() + " - Ano: " + livro.getAnoPublicacao() );
            System.out.println("|| ---------------------------------------------------");
        }
    }

    public void listarUsuarios(List<Usuario> usuarios){
        for(Usuario usuario : usuarios){
            System.out.println("|| ["+ usuario.getId() + "] " + usuario.getNome() + " - E-mail: " + usuario.getEmail() );
            System.out.println("|| ---------------------------------------------------");
        }
    }

    public void listarEmprestimos(Map<Integer, String> emprestimos){
        for(Map.Entry<Integer, String> s:  emprestimos.entrySet()){
            System.out.println(s.getValue());
            System.out.println("|| ---------------------------------------------------");
        }
    }

    public void cadastrarEmprestimo(){
        System.out.println("\n|| ------- CADASTRAR EMPRÉSTIMO -------");
        try{
            List<Livro> livros = livroRepository.listarLivros();
            if(livros.isEmpty()){
                System.out.println("|| [ERRO] -> Nenhum livro encontrado!");
            }else{
                listarLivros(livros);
                int idLivro = capturarOpcao("|| Insira o id do livro: ", sc);

                if(livros.stream().anyMatch(livro -> livro.getId() == idLivro)){
                    List<Usuario> usuarios = usuarioRepository.listaUsuarios();
                    System.out.println("");
                    System.out.println("|| ---- USUÁRIOS ----");
                    listarUsuarios(usuarios);
                    int idUsuario = capturarOpcao("|| Insira o id do usuário: ", sc);


                    if(usuarios.stream().anyMatch(usuario -> usuario.getId() == idUsuario)){
                        var emp = new Emprestimo(idLivro, idUsuario, LocalDate.now());
                        empService.cadastrarEmprestimo(emp);

                    }else{
                        System.out.println("\n|| [ERRO] -> Nenhum usuário encontrado!\n");
                    }
                }else{
                    System.out.println("\n|| [ERRO] -> Nenhum livro encontrado!\n");
                }
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

        public void cadastrarUsuario(){
            System.out.println("\n|| ------- CADASTRAR USUÁRIO -------");
            System.out.print("|| Insira o nome do usuário: ");
            String nome = sc.nextLine();

            System.out.print("|| Insira o e-mail do usuário: ");
            String email = sc.nextLine();


            var u = new Usuario(nome, email);
            usuarioService.cadastrarUsuario(u);
        }

        public void devolverLivro() {
            try {
                System.out.println("\n|| ----- EMPRÉSTIMOS -----");
                Map<Integer, String> emprestimos = emprestimoRepository.listarEmprestimos();
                if(emprestimos.isEmpty()){
                    System.out.println("\n|| [ERRO] -> Nenhum empréstimo encontrado!\n");
                }else{
                    listarEmprestimos(emprestimos);

                    int idEmprestimo = capturarOpcao("\n|| Insira o id do emprestimo: ", sc);

                    if(emprestimos.containsKey(idEmprestimo)){
                        System.out.print("|| Insira a data da devolução: ");
                        String dataDevolucao = sc.nextLine();
                        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                        LocalDate data = LocalDate.parse(dataDevolucao, formatador);
                        livroService.devolverLivro(idEmprestimo, data);
                    }else{
                        System.out.println("\n|| [ERRO] -> Nenhum emprestimo encontrado!\n");
                    }


                }

            }catch (SQLException e){
                System.out.println(e.getMessage());
            }
        }

        public void consultarLivros(List<Livro > livros) {
            System.out.println("\n|| ----- CONSULTAR LIVROS ----- |");
            if (livros.isEmpty()) {
                System.out.println("\n|| [ERRO] -> Nenhum livro encontrado!\n");
            } else {
                for (Livro livro : livros) {
                    System.out.println("|| ID: " + livro.getId() + " | " + livro.getTitulo());
                    System.out.println("|| ID: " + livro.getAutor() + " | " + livro.getAnoPublicacao());
                    System.out.println("|| -------------------------------------------------");
                }
             System.out.println("");
            }
        }

        public void consultarEmprestimos(Map<Integer, String> emprestimos){
            System.out.println("\n|| ----- CONSULTAR EMPRÉSTIMOS ----- |");

            if(emprestimos.isEmpty()){
                System.out.println("\n|| [ERRO] -> Nenhum empréstimo encontrado!\n");
            }else{

                emprestimos.forEach((emprestimoId, emprestimo) -> {
                    System.out.println(emprestimo);
                    System.out.println("|| -------------------------------------------------");
                });
                System.out.println("");
            }
        }
}
