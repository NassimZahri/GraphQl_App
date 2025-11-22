package org.project.graphql_tp.Services;

import org.project.graphql_tp.models.Centre;
import org.project.graphql_tp.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {

    @Autowired
    private CentreRepository centreRepository;

    public List<Centre> centres() {
        return centreRepository.findAll();
    }

    public Centre getCentre(int id) {
        return centreRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Centre not found with id: " + id));
    }
}
