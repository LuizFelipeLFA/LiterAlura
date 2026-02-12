package com.lipao.LiterAlura.Repository;

import com.lipao.LiterAlura.Model.Autor;
import com.lipao.LiterAlura.Model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findLivroByIdioma(String idioma);

}
