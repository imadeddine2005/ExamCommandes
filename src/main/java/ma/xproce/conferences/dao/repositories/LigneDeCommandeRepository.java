package ma.xproce.conferences.dao.repositories;

import ma.xproce.conferences.dao.entities.LigneDeCommande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LigneDeCommandeRepository extends JpaRepository<LigneDeCommande, Integer> {
}
