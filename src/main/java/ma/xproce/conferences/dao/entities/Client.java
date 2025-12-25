package ma.xproce.conferences.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String nom;
    private String email;
    private String adresseLivraison;

    @OneToMany(mappedBy = "client", fetch = FetchType.LAZY)
    private Collection<Commande> commandes;
}
