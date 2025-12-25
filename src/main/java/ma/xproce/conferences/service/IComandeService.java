package ma.xproce.conferences.service;

import ma.xproce.conferences.dao.entities.Commande;
import ma.xproce.conferences.dao.entities.LigneDeCommande;
import ma.xproce.conferences.dao.entities.Produit;

import java.util.List;

public interface IComandeService {
    public int updateProductStock(Integer productId, int quantityChange);
    public Commande passerCommande(Integer clientId, List<LigneDeCommande> lignesCommandes);
    public List<Commande> getCommandeByClient(Integer clientId);
    public Produit getProduitById(Integer produitId);
}
