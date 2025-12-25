package ma.xproce.conferences.web;


import ma.xproce.conferences.dao.entities.LigneDeCommande;
import ma.xproce.conferences.dao.entities.Produit;
import ma.xproce.conferences.dao.repositories.ProduitRepository;
import ma.xproce.conferences.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CommandeController {
    @Autowired
    private CommandeService commandeService;


    @GetMapping("/client/{clientId}/commandes")
    public String showComandesByClient(@PathVariable("clientId") Integer clientId, Model model) {
        model.addAttribute("commandes", commandeService.getCommandeByClient(clientId));
        return "listeCommandes";
    }

    
    @PostMapping("/commande/nouvelle")
    public String passerCommandeNouvelle(@RequestParam("clientid") Long clientid,
                                         @RequestParam("productids") List<Integer> products,
                                         @RequestParam("quantities") List<Integer> quantities) {
        
        List<LigneDeCommande> lignesCommandes = new ArrayList<>();
        
        for (int i = 0; i < products.size(); i++) {
            LigneDeCommande ligne = new LigneDeCommande();

        }
        

        return "redirect:/commandes";
    }


}
