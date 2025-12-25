package ma.xproce.conferences.dao.repositories;

import ma.xproce.conferences.dao.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}
