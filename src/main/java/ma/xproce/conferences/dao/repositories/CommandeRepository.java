package ma.xproce.conferences.dao.repositories;

import ma.xproce.conferences.dao.entities.Client;
import ma.xproce.conferences.dao.entities.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {
    List<Commande> findByClient(Client client);
}
