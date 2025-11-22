package org.project.graphql_tp;

import org.project.graphql_tp.models.Centre;
import org.project.graphql_tp.models.Etudiant;
import org.project.graphql_tp.models.Genre;
import org.project.graphql_tp.repositories.CentreRepository;
import org.project.graphql_tp.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class TpGraphQlApplication implements CommandLineRunner {
    @Autowired
    EtudiantRepository etudiantRepository;
    @Autowired
    CentreRepository centreRepository;

    public static void main(String[] args) {
        SpringApplication.run(TpGraphQlApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Centre centre = Centre.builder()
                .nom("Centre A")
                .adresse("Maarif")
                .build();
        centreRepository.save(centre);

        Etudiant etudiant = Etudiant.builder()
                .nom("Hamid")
                .prenom("Alami")
                .genre(Genre.Homme)
                .centre(centre)
                .build();
        etudiantRepository.save(etudiant);

    }
}
