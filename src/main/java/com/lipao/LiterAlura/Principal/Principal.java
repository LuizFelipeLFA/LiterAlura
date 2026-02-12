package com.lipao.LiterAlura.Principal;

import com.lipao.LiterAlura.DTO.Dados;
import com.lipao.LiterAlura.DTO.DadosAutor;
import com.lipao.LiterAlura.DTO.DadosLivro;
import com.lipao.LiterAlura.Model.Autor;
import com.lipao.LiterAlura.Model.Livro;
import com.lipao.LiterAlura.Repository.AutorRepository;
import com.lipao.LiterAlura.Repository.LivroRepository;
import com.lipao.LiterAlura.Service.ConsumoApi;
import com.lipao.LiterAlura.Service.ConverteDados;

import java.util.List;
import java.util.Scanner;

public class Principal {

    Scanner sc = new Scanner(System.in);
    ConsumoApi consumo = new ConsumoApi();
    ConverteDados converte = new ConverteDados();
    private final String URL = "https://gutendex.com/books/?search=";

    private LivroRepository livroRepository;
    private AutorRepository autorRepository;
    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0){
            try {
                System.out.println("------ Livraria ------");
                System.out.println("""
                    Escolha uma opção:
                    1. Buscar livro pelo título
                    2. Buscar livros registrados
                    3. Listar autores registrados
                    4. Listar autores vivos em um determinado ano
                    5. Listar livros em um determinado idioma
                    0. Sair                    
                    """);

                var entrada = sc.nextLine();
                var opcaoEscolhida = Integer.parseInt(entrada);

                switch (opcaoEscolhida){
                    case 1 -> getDadosLivro();
                    case 2 -> listarLivros();
                    case 3 -> listarAutores();
                    case 4 -> listarAutoresvivos();
                    case 5 -> listarLivrosIdioma();
                    case 0 -> {
                        System.out.println("Encerrando...");
                        opcao = 0;
                    }
                    default -> System.out.println("Comando invalido, tente novamente...");
                }

            } catch (NumberFormatException e) {
                System.out.println("Erro! Por favor digite alguma das opções.");
            }
        }
    }

    private void listarLivrosIdioma() {
        System.out.println("Digite a sigla do idioma para a busca: ");
        var idioma = sc.nextLine();

        List<Livro> livrosPorIdioma = livroRepository.findLivroByIdioma(idioma);
        for (Livro livro : livrosPorIdioma) {
            System.out.println(livro.toString());
        }
    }

    private void listarAutoresvivos() {
        System.out.println("Digite um ano para a busca: ");

        try {
            String entrada = sc.nextLine();
            Integer anoBusca = Integer.parseInt(entrada);

            List<Autor> autoresPorAno = autorRepository.buscarAutoresVivosNoAno(anoBusca);

            for (Autor autor : autoresPorAno) {
                System.out.println("Autor:" + autor.getNome());
                System.out.println("Data de nascimento: " + autor.getAnoNascimento());
                if (autor.getAnoFalecimento() != null) {
                    String sufixo = (autor.getAnoFalecimento() < 0) ? " A.C." : "";
                    System.out.println("Falecimento: " + Math.abs(autor.getAnoFalecimento()) + sufixo);
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Erro! Por favor digite um ano para a busca.");
        }
    }

    private void listarAutores() {
        List<Autor> autores = autorRepository.findAll();
        for (Autor autor : autores) {
            System.out.println("Autor:" + autor.getNome());
            System.out.println("Data de nascimento: " + autor.getAnoNascimento());
            if (autor.getAnoFalecimento() != null) {
                    String sufixo = (autor.getAnoFalecimento() < 0) ? " A.C." : "";
                    System.out.println("Falecimento: " + Math.abs(autor.getAnoFalecimento()) + sufixo);
            }
        }
    }

    private void listarLivros() {
        List<Livro> livros = livroRepository.findAll();
        for (Livro livro : livros) {
            System.out.println(livro.toString());
        }

    }

    private void getDadosLivro() {
        System.out.println("Digite o nome do livro: ");
        var livroEscolhido = sc.nextLine();

        String livroJson = consumo.obterDados(URL + livroEscolhido.replace(" ", "%20"));
        Dados dadosApi = converte.obterDados(livroJson, Dados.class);

        if (dadosApi.resultados() != null && !dadosApi.resultados().isEmpty()) {
            DadosLivro primeiroLivro = dadosApi.resultados().get(0);
            System.out.println("Livro encontrado: " + primeiroLivro);
            salvaLivro(primeiroLivro);
        } else {
            System.out.println("Livro nao encontrado!");
        }
    }

    private void salvaLivro(DadosLivro dadosLivro) {
        Livro livro =  new Livro(dadosLivro);
        DadosAutor dadosAutor = dadosLivro.autor().get(0);
        Autor autor = new Autor(dadosAutor);
        livro.setAutor(autor);
        livroRepository.save(livro);
        System.out.println("Livro salvo com sucesso!");


    }
}
