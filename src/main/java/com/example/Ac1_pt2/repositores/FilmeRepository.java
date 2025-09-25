package com.example.Ac1_pt2.repositores;

import com.example.Ac1_pt2.models.Filme;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmeRepository extends JpaRepository<Filme, Long> {
    List<Filme>findByDuracaoGreaterThan(Integer duracao);
    List<Filme>findByDuracaoLessThan(Integer duracao);
    List<Filme>findByTituloStartingWith(String titulo);
}
