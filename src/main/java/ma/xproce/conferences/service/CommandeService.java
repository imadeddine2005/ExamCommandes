package ma.xproce.conferences.service;

import ma.xproce.conferences.dao.entities.*;
import ma.xproce.conferences.dao.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommandeService implements IComandeService {

    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private LigneDeCommandeRepository ligneDeCommandeRepository;

    @Override
    public int updateProductStock(Integer productId, int quantityChange) {
        Produit produit = produitRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Produit avec ID " + productId + " introuvable"));
        
        produit.setQuantite(produit.getQuantite() + quantityChange);
        produitRepository.save(produit);
        return produit.getQuantite();
    }

    @Override
    public List<Commande> getCommandeByClient(Integer clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client avec ID " + clientId + " introuvable"));

        return commandeRepository.findByClient(client);
    }

    @Override
    public Commande passerCommande(Integer clientId, List<LigneDeCommande> lignesCommandes) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client avec ID " + clientId + " introuvable"));

        Commande commande = new Commande();
        commande.setClient(client);
        commande.setStatut(StatutCommande.EN_ATTENTE);

        commande = commandeRepository.save(commande);

        for (LigneDeCommande ligne : lignesCommandes) {
            ligne.setCommande(commande);
            ligneDeCommandeRepository.save(ligne);
        }

        return commande;
    }

    @Override
    public Produit getProduitById(Integer produitId) {
        return produitRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit avec ID " + produitId + " introuvable"));
    }

}
