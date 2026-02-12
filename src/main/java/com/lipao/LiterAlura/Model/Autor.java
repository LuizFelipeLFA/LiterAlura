package com.lipao.LiterAlura.Model;

import com.lipao.LiterAlura.DTO.DadosAutor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "autores")
public class Autor {

    public Autor() {}

    public Autor (DadosAutor dadosAutor) {
        this.nome = dadosAutor.nome();
        this.anoFalecimento = dadosAutor.anoMorte();
        this.anoNascimento = dadosAutor.anoNascimento();
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "autor",  fetch = FetchType.EAGER,  cascade = CascadeType.ALL)
    private List<Livro> livros = new ArrayList<>();

    @Column(unique = true)
    private String nome;

    private Integer anoFalecimento;

    private Integer anoNascimento;
}