package com.example.Ac1_pt2.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false)
    private Integer duracao;

    @ManyToOne
    @JoinColumn(name = "diretor_id")
    @ToString.Exclude
    private Diretor diretor;

    public Filme(String titulo, Integer duracao) {
        this.titulo = titulo;
        this.duracao = duracao;
    }
    public Filme(Filme f, Diretor diretor) {
        this.duracao = f.getDuracao();
        this.titulo = f.getTitulo();
        this.id = f.getId();
        this.diretor = diretor;
    }
}
