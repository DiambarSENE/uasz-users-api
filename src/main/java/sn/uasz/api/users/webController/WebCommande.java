package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.uasz.api.users.client.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.Departement;
import sn.uasz.spi.users.model.Role;
import sn.uasz.spi.users.model.Ufr;
import sn.uasz.spi.users.model.User;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Controller
public class WebCommande {
    @Autowired
    private UserService userService;

    @RequestMapping("/chefDepartement/list-orders")
    public String orders(Model model,Principal principal) throws Exception {
        //if(principal == null){
          //  return "redirect:/index";
       // }
        //String username = principal.getName();
        //UserDto userEmail = userService.findByEmail(username);

        model.addAttribute("commandes", ClientCommande.getCommandes());
        return "/chefDepartement/list-orders";

    }
    @RequestMapping("/chefDepartement/orders-detail/{id}")
    public String commandeByUserEmail(Model model,Principal principal,@PathVariable(name = "id") Integer id) throws Exception {
       /*
       if(principal == null){
            return "redirect:/index";
        }
         */
        Commande commande = ClientCommande.getCommandeById(id);
        model.addAttribute("statusId",ClientCommande.getAllStatus());
        model.addAttribute("commandeId", commande);
        //model.addAttribute("lignes", commande.panier.lignes);
        model.addAttribute("user", userService.findByEmail(commande.getUserEmail()));

        List<Product> product =new ArrayList<>();
        for (Ligne ligne : commande.panier.lignes){
            if (product.size() == 0){
                product.add(ClientProduct.getProductbyid(ligne.getProd()));
            } else {
                Product product1 =  ClientProduct.getProductbyid(ligne.getProd());
                if (!product.contains(product1)){
                    product.add(product1);
                }
            }
           // product.add(ClientProduct.getProductbyid(ligne.getProd()));
        }
        model.addAttribute("produit", product);
        return "/chefDepartement/orders-detail";



    }

    @GetMapping("/monCommande")
    public String checkout(HttpServletRequest request, Model model, Principal principal) throws Exception {
        if(principal == null){
         return "redirect:/connexion";
        }
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        String username = principal.getName();

        UserDto user = userService.findByEmail(username);
        Panier cart =  ClientPanier.getCartBySession(sessionToken);
        Commande commande = new Commande();
        commande.setUserEmail(user.getEmail());
        commande.setPanier(cart);
        ClientCommande.passerCommande(commande);

        return "redirect:/commande";
    }
    @GetMapping("/commande")
    public String commandeId(HttpServletRequest request, Model model, Principal principal) throws Exception {

        if(principal == null) {
            return "redirect:/connexion";
        }
        String username = principal.getName();

        UserDto user = userService.findByEmail(username);
        List<Commande> commande = ClientCommande.getCommandeByUser(user.getEmail());
        model.addAttribute("commandeId",commande);

        List<Product> product = new ArrayList<>();
        for (Commande commande1 : commande){
            for (Ligne ligne : commande1.getPanier().getLignes()){
                if (product.size() == 0){
                    product.add(ClientProduct.getProductbyid(ligne.getProd()));
                } else {
                    Product product1 =  ClientProduct.getProductbyid(ligne.getProd());
                    if (!product.contains(product1)){
                        product.add(product1);
                    }
                }

            }
        }
        model.addAttribute("statusId",ClientCommande.getAllStatus());
        model.addAttribute("produit", product);
        return "/commande";
    }

    @PostMapping("/editOrder")
    public String editOrder(@ModelAttribute Commande commande) throws Exception {
        ClientCommande.modifierCommande(commande);
        return "redirect:/chefDepartement/list-orders";
    }
    @GetMapping("/chefDepartement/update-orders/{id}")
    public String updateOrder(@PathVariable("id") Integer id, Model model) throws Exception {
        model.addAttribute("commandeUser", ClientCommande.getCommandeById(id));
        model.addAttribute("commande", new Commande());
        model.addAttribute("status", ClientCommande.getAllStatus());

        return "/chefDepartement/update-orders";
    }
    @PostMapping("/editLigne")
    public String editLigne(@ModelAttribute Ligne ligne, HttpServletRequest request, Model model) throws Exception {
        ClientLigne.modifierLigne(ligne);
        model.addAttribute("message" , "status modifier avec succes");
        return "redirect:" + request.getHeader("Referer");
    }
    @GetMapping("/chefDepartement/update-ligne/{idLigne}")
    public String updateLigne(@PathVariable("idLigne") Integer idLigne, Model model) throws Exception {
        model.addAttribute("ligneById", ClientLigne.getLignebyid(idLigne));
        model.addAttribute("ligne", new Ligne());
        model.addAttribute("allStatus", ClientCommande.getAllStatus());
        return "/chefDepartement/update-ligne";
    }
/*
    @GetMapping("/admin/deleteLigne/{id}")
    public String deleteLigne(@PathVariable("id") int id, Principal principal) throws Exception {

       if(principal == null){
            return "redirect:/index";
        }

        ClientLigne.deleteLignebyid(id);
        return "redirect:/admin/orders-detail";
    }


 */
    @GetMapping("/chefDepartement/delete-commande/{id}")
    public String supprimerCommande(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientCommande.supprimerCommande(id);
        return "redirect:/chefDepartement/list-orders";
    }

//******************************************************************************************************************
@RequestMapping("/responsableMatiere/list-orders")
public String order(Model model,Principal principal) throws Exception {
    //if(principal == null){
    //  return "redirect:/index";
    // }
    //String username = principal.getName();
    //UserDto userEmail = userService.findByEmail(username);

    model.addAttribute("commandes", ClientCommande.getCommandes());
    return "/responsableMatiere/list-orders";

}
    @RequestMapping("/responsableMatiere/orders-detail/{id}")
    public String commandeByUserEmai(Model model,Principal principal,@PathVariable(name = "id") Integer id) throws Exception {
       /*
       if(principal == null){
            return "redirect:/index";
        }
         */
        Commande commande = ClientCommande.getCommandeById(id);
        model.addAttribute("statusId",ClientCommande.getAllStatus());
        model.addAttribute("commandeId", commande);
        //model.addAttribute("lignes", commande.panier.lignes);
        model.addAttribute("user", userService.findByEmail(commande.getUserEmail()));

        List<Product> product =new ArrayList<>();
        for (Ligne ligne : commande.panier.lignes){
            if (product.size() == 0){
                product.add(ClientProduct.getProductbyid(ligne.getProd()));
            } else {
                Product product1 =  ClientProduct.getProductbyid(ligne.getProd());
                if (!product.contains(product1)){
                    product.add(product1);
                }
            }
            // product.add(ClientProduct.getProductbyid(ligne.getProd()));
        }
        model.addAttribute("produit", product);
        return "/responsableMatiere/orders-detail";

    }


    @PostMapping("/editOrde")
    public String editOrde(@ModelAttribute Commande commande) throws Exception {
        ClientCommande.modifierCommande(commande);
        return "redirect:/responsableMatiere/list-orders";
    }
    @GetMapping("/responsableMatiere/update-orders/{id}")
    public String updateOrde(@PathVariable("id") Integer id, Model model) throws Exception {
        model.addAttribute("commandeUser", ClientCommande.getCommandeById(id));
        model.addAttribute("commande", new Commande());
        model.addAttribute("status", ClientCommande.getAllStatus());

        return "/responsableMatiere/update-orders";
    }
    @PostMapping("/editLign")
    public String editLign(@ModelAttribute Ligne ligne, HttpServletRequest request, Model model) throws Exception {
        ClientLigne.modifierLigne(ligne);
        model.addAttribute("message" , "status modifier avec succes");
        return "redirect:" + request.getHeader("Referer");
    }
    @GetMapping("/responsableMatiere/update-ligne/{idLigne}")
    public String updateLign(@PathVariable("idLigne") Integer idLigne, Model model) throws Exception {
        model.addAttribute("ligneById", ClientLigne.getLignebyid(idLigne));
        model.addAttribute("ligne", new Ligne());
        model.addAttribute("allStatus", ClientCommande.getAllStatus());
        return "/responsableMatiere/update-ligne";
    }
    /*
        @GetMapping("/admin/deleteLigne/{id}")
        public String deleteLigne(@PathVariable("id") int id, Principal principal) throws Exception {

           if(principal == null){
                return "redirect:/index";
            }

            ClientLigne.deleteLignebyid(id);
            return "redirect:/admin/orders-detail";
        }


     */
    @GetMapping("/responsableMatiere/delete-commande/{id}")
    public String supprimerComm(@PathVariable(name = "id") int id, Model model) throws Exception {
        ClientCommande.supprimerCommande(id);
        return "redirect:/responsableMatiere/list-orders";
    }





}
