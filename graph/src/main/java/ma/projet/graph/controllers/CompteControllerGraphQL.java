package ma.projet.graph.controllers;

import ma.projet.graph.entities.Compte;
import ma.projet.graph.repositories.CompteRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import ma.projet.graph.entities.SoldeStats;
import java.util.List;

@Controller
public class CompteControllerGraphQL {
    private final CompteRepository compteRepository;

    public CompteControllerGraphQL(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @QueryMapping
    public List<Compte> allComptes() {
        return compteRepository.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id) {
        if (id == null) {
            throw new RuntimeException("ID cannot be null");
        }
        Compte compte = compteRepository.findById(id).orElse(null);
        if (compte == null)
            throw new RuntimeException(String.format("Compte %s not found", id));
        else
            return compte;
    }

    @MutationMapping
    public Compte saveCompte(@Argument Compte compte) {
        if (compte == null) {
            throw new RuntimeException("Compte cannot be null");
        }
        return compteRepository.save(compte);
    }

    @QueryMapping
    public SoldeStats totalSolde() {
        long count = compteRepository.count();
        // This method (sumSoldes) will need to be defined in the CompteRepository.
        double sum = compteRepository.sumSoldes();
        double average = count > 0 ? sum / count : 0;

        return new SoldeStats(count, sum, average);
    }
}
