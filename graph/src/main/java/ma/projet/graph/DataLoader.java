package ma.projet.graph;

import ma.projet.graph.entities.Compte;
import ma.projet.graph.entities.TypeCompte;
import ma.projet.graph.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class DataLoader {

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(null, 1500.0, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, 3000.0, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, 2000.0, new Date(), TypeCompte.COURANT));
        };
    }
}
