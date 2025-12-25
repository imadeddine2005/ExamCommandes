package ma.xproce.conferences.dao.repositories;

import ma.xproce.conferences.dao.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
