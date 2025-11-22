package org.project.graphql_tp.mappers;

import org.project.graphql_tp.dtos.EtudiantDTO;
import org.project.graphql_tp.models.Centre;
import org.project.graphql_tp.models.Etudiant;
import org.project.graphql_tp.repositories.CentreRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired
    CentreRepository centreRepository;
    public void toEtudiant(Etudiant et, EtudiantDTO dto) {
        Centre centre= centreRepository.findById(dto.centreId()).orElse(null);
        if (dto != null) {
            BeanUtils.copyProperties(et,dto);
            et.setCentre(centre);
        }
    }
}
