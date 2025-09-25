package com.example.Ac1_pt2;

import com.example.Ac1_pt2.models.Diretor;
import com.example.Ac1_pt2.models.Filme;
import com.example.Ac1_pt2.repositores.DiretorRepository;
import com.example.Ac1_pt2.repositores.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Ac1Pt2Application {

    @Bean
    public CommandLineRunner init(
            @Autowired FilmeRepository filmeRepository,
            @Autowired DiretorRepository diretorRepository) {
        return args -> {

            var f1 = filmeRepository.save(new Filme("F1", 155));
            var f2 = filmeRepository.save(new Filme("Senhor Dos Aneis: A Sociedade do Anel", 178));
            var f3 = filmeRepository.save(new Filme("Senhor Dos Aneis: As Duas Torres", 179));
            var f4 = filmeRepository.save(new Filme("Senhor Dos Aneis: O Retorno do Rei", 201));

            var d1 = diretorRepository.save(new Diretor("Ron Howard", List.of(f1)));
            var d2 = diretorRepository.save(new Diretor("Peter Jackson", List.of(f2, f3, f4)));

            filmeRepository.save(new Filme(f1,d1));
            filmeRepository.save(new Filme(f2,d2));
            filmeRepository.save(new Filme(f3,d2));
            filmeRepository.save(new Filme(f4,d2));



            System.out.println("Filmes: ");

            System.out.println("\n Duracao maior que 160 minutos");
            filmeRepository.findByDuracaoGreaterThan(160).forEach(System.out::println);

            System.out.println("\n Duracao menor que 178 minutos");
            filmeRepository.findByDuracaoLessThan(178).forEach(System.out::println);

            System.out.println("\n Filmes que comecam com 'S'");
            filmeRepository.findByTituloStartingWith("S").forEach(System.out::println);

            System.out.println("Diretores: ");

            System.out.println("\n Diretores que comecam com P");
            diretorRepository.findByNomeStartingWith("P").forEach(System.out::println);

            System.out.println("\n Diretores pelo id ");
            Diretor diretorById = diretorRepository.findById(1L).orElseThrow();
            System.out.println(diretorById);
        };

    }



	public static void main(String[] args) {
		SpringApplication.run(Ac1Pt2Application.class, args);
	}

}
