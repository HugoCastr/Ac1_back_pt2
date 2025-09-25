package com.example.Ac1_pt2.repositores;

import com.example.Ac1_pt2.models.Diretor;
import com.example.Ac1_pt2.models.Filme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DiretorRepository extends JpaRepository<Diretor, Long> {
    List<Diretor> findByNomeStartingWith(String titulo);

    @Query("SELECT d FROM Diretor d LEFT JOIN FETCH d.filmes WHERE d.id = :id")
    Optional<Diretor> findDiretorWithFilmesById(@Param("id") Long id);
}
