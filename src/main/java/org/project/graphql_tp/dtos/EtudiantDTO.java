package org.project.graphql_tp.dtos;

import org.project.graphql_tp.models.Genre;

public record EtudiantDTO(
        String nom,
        String prenom,
        Genre genre,
        Long centreId
) {
}
