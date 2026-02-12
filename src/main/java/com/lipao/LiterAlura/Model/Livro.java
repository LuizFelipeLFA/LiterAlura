package com.lipao.LiterAlura.Model;

import com.lipao.LiterAlura.DTO.DadosLivro;
import jakarta.persistence.*;
import lombok.Setter;

@Entity
@Table(name = "livros")
public class Livro {

    public Livro() {
    }

    public Livro(DadosLivro dadosLivro) {
        this.titulo = dadosLivro.titulo();
        this.numeroDownloads = dadosLivro.numeroDownloads();
        this.idioma = dadosLivro.linguagens().get(0);
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(cascade = CascadeType.ALL)
    @Setter
    private Autor autor;

    @Column(unique = true)
    private String titulo;

    private String idioma;

    private Integer numeroDownloads;

    @Override
    public String toString() {
        return "---------------- LIVRO ----------------" +
                "\nTítulo: " + titulo +
                "\nAutor: " + (autor != null ? autor.getNome() : "Desconhecido") +
                "\nIdioma: " + idioma +
                "\nDownloads: " + numeroDownloads +
                "\n---------------------------------------";
    }
}
