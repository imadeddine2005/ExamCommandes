package ma.xproce.conferences;

import ma.xproce.conferences.dao.entities.*;
import ma.xproce.conferences.dao.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class ConferencesApplication implements CommandLineRunner {

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ProduitRepository produitRepository;
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private LigneDeCommandeRepository ligneDeCommandeRepository;

    public static void main(String[] args) {
        SpringApplication.run(ConferencesApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Créer des clients
        Client client1 = new Client();
        client1.setNom("Ahmed Alami");
        client1.setEmail("ahmed.alami@email.com");
        client1.setAdresseLivraison("123 Rue Mohammed V, Casablanca");
        clientRepository.save(client1);

        Client client2 = new Client();
        client2.setNom("Fatima Zahra");
        client2.setEmail("fatima.zahra@email.com");
        client2.setAdresseLivraison("45 Avenue Hassan II, Rabat");
        clientRepository.save(client2);

        Client client3 = new Client();
        client3.setNom("Youssef Benani");
        client3.setEmail("youssef.benani@email.com");
        client3.setAdresseLivraison("78 Boulevard Zerktouni, Marrakech");
        clientRepository.save(client3);

        // Créer des produits
        Produit produit1 = new Produit();
        produit1.setNom("Laptop HP");
        produit1.setDescription("Ordinateur portable HP 15 pouces, 8GB RAM, 256GB SSD");
        produit1.setPrix(6500.00);
        produit1.setQuantite(50);
        produitRepository.save(produit1);

        Produit produit2 = new Produit();
        produit2.setNom("Souris sans fil");
        produit2.setDescription("Souris optique sans fil, ergonomique");
        produit2.setPrix(150.00);
        produit2.setQuantite(200);
        produitRepository.save(produit2);

        Produit produit3 = new Produit();
        produit3.setNom("Clavier mécanique");
        produit3.setDescription("Clavier mécanique RGB, switches bleus");
        produit3.setPrix(450.00);
        produit3.setQuantite(100);
        produitRepository.save(produit3);

        Produit produit4 = new Produit();
        produit4.setNom("Écran 24 pouces");
        produit4.setDescription("Moniteur LED Full HD 24 pouces");
        produit4.setPrix(1200.00);
        produit4.setQuantite(75);
        produitRepository.save(produit4);

        Produit produit5 = new Produit();
        produit5.setNom("Webcam HD");
        produit5.setDescription("Webcam 1080p avec microphone intégré");
        produit5.setPrix(350.00);
        produit5.setQuantite(150);
        produitRepository.save(produit5);

        // Créer des commandes pour client1
        Commande commande1 = new Commande();
        commande1.setClient(client1);
        commande1.setStatut(StatutCommande.CONFIRMEE);
        commandeRepository.save(commande1);

        LigneDeCommande ligne1_1 = new LigneDeCommande();
        ligne1_1.setCommande(commande1);
        ligne1_1.setProduit(produit1);
        ligne1_1.setQuantite(1);
        ligneDeCommandeRepository.save(ligne1_1);

        LigneDeCommande ligne1_2 = new LigneDeCommande();
        ligne1_2.setCommande(commande1);
        ligne1_2.setProduit(produit2);
        ligne1_2.setQuantite(2);
        ligneDeCommandeRepository.save(ligne1_2);

        // Commande 2 pour client1
        Commande commande2 = new Commande();
        commande2.setClient(client1);
        commande2.setStatut(StatutCommande.EN_ATTENTE);
        commandeRepository.save(commande2);

        LigneDeCommande ligne2_1 = new LigneDeCommande();
        ligne2_1.setCommande(commande2);
        ligne2_1.setProduit(produit3);
        ligne2_1.setQuantite(1);
        ligneDeCommandeRepository.save(ligne2_1);

        // Créer des commandes pour client2
        Commande commande3 = new Commande();
        commande3.setClient(client2);
        commande3.setStatut(StatutCommande.EXPEDIEE);
        commandeRepository.save(commande3);

        LigneDeCommande ligne3_1 = new LigneDeCommande();
        ligne3_1.setCommande(commande3);
        ligne3_1.setProduit(produit4);
        ligne3_1.setQuantite(2);
        ligneDeCommandeRepository.save(ligne3_1);

        LigneDeCommande ligne3_2 = new LigneDeCommande();
        ligne3_2.setCommande(commande3);
        ligne3_2.setProduit(produit5);
        ligne3_2.setQuantite(1);
        ligneDeCommandeRepository.save(ligne3_2);

        // Commande pour client3
        Commande commande4 = new Commande();
        commande4.setClient(client3);
        commande4.setStatut(StatutCommande.ANNULEE);
        commandeRepository.save(commande4);

        LigneDeCommande ligne4_1 = new LigneDeCommande();
        ligne4_1.setCommande(commande4);
        ligne4_1.setProduit(produit1);
        ligne4_1.setQuantite(1);
        ligneDeCommandeRepository.save(ligne4_1);

        System.out.println("====================================");
        System.out.println("Données insérées avec succès !");
        System.out.println("Clients créés: " + clientRepository.count());
        System.out.println("Produits créés: " + produitRepository.count());
        System.out.println("Commandes créées: " + commandeRepository.count());
        System.out.println("====================================");
    }

}
