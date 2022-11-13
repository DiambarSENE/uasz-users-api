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
public class WebPanier {

    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;

    //==================================== AND ADMIN  AND ADMIN AND ADMIN ADMIN ADMIN ADMIN ADMIN =====================

    @PostMapping("/addToCart")
    public String addToCart(@RequestParam("quantity") int quantity, HttpServletRequest request, Model model,
                            @RequestParam("id") int idProduit, double prixUnitaire,String soustraction) throws Exception {
    String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");

        if (sessionToken == null ) {
            sessionToken = UUID.randomUUID().toString();
            request.getSession().setAttribute("sessiontToken", sessionToken);
            ClientPanier.ajouterProduitDansLePanier(quantity, sessionToken, idProduit,prixUnitaire);
        } else {
            for (Ligne ligne :  ClientPanier.getCartBySession(sessionToken).getLignes()){
                if (ligne.getProd() == idProduit && ((ligne.getQuantite() + quantity) < 6) && soustraction == null){
                    ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                    break;
                }else if (ligne.getProd() != idProduit && ((ligne.getQuantite() + quantity) < 6) && soustraction == null){
                    ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                    break;
                }
            }
        }
        if (soustraction != null) {
            for (Ligne ligne :  ClientPanier.getCartBySession(sessionToken).getLignes()){
                if (ligne.getProd() == idProduit && ligne.getQuantite() >= 1 && ligne.getQuantite() >= quantity){
                    //if(ligne.getQuantite() >= 1 && ligne.getQuantite() >= quantity){
                        ClientPanier.addToExistingCartProductId(quantity*(-1), sessionToken, idProduit,prixUnitaire);
                }
                else if (ligne.getProd() == idProduit && ligne.getQuantite() < quantity && ligne.getQuantite() >= 1) {
                        ClientPanier.addToExistingCartProductId(ligne.getQuantite()*(-1), sessionToken, idProduit,prixUnitaire);
                }else {
                        return "redirect:" + request.getHeader("Referer");
                    }
                }
            }
        return "redirect:" + request.getHeader("Referer");
        //return "redirect:/home";

    }
    @GetMapping("/cart")
    public String cart(Model model, HttpServletRequest request) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null) {
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("categorie",  ClientCategorie.geCategorie());

            List<Ufr> ufrs = ufrService.getAllUfr();
            List<Departement> departements = departementService.getAllDepartement();
            List<Role> roles = roleService.getAllRole();

            model.addAttribute("ufrs", ufrs);
            model.addAttribute("departements", departements);
            model.addAttribute("roles", roles);
            model.addAttribute("user", new User());

        }
        return "/cart";
    }
    @GetMapping("/panier")
    public String showCartView(HttpServletRequest request, Model model, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (sessionToken == null){
            model.addAttribute("panierSession", new Panier());

            List<Ufr> ufrs = ufrService.getAllUfr();
            List<Departement> departements = departementService.getAllDepartement();
            List<Role> roles = roleService.getAllRole();

            model.addAttribute("ufrs", ufrs);
            model.addAttribute("departements", departements);
            model.addAttribute("roles", roles);
            model.addAttribute("user", new User());
        }
        else {

            List<Ufr> ufrs = ufrService.getAllUfr();
            List<Departement> departements = departementService.getAllDepartement();
            List<Role> roles = roleService.getAllRole();

            model.addAttribute("ufrs", ufrs);
            model.addAttribute("departements", departements);
            model.addAttribute("roles", roles);
            model.addAttribute("user", new User());


            List<Product> produits = new ArrayList<>();
            Product product;
            for (Ligne ligne : ClientPanier.getCartBySession(sessionToken).getLignes()) {
                product = ClientProduct.getProductbyid(ligne.getProd());
                produits.add(product);
            }
            model.addAttribute("produit", produits);
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
            //model.addAttribute("panierSessionLigne" + ClientPanier.getCartBySession(sessionToken).lignes);

        }

        return "/cart";
    }

    @GetMapping("/supprimerLigne/{id}")
    public String supprimerLigneId(@PathVariable("id") int id, HttpServletRequest request) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        ClientPanier.supprimerLigne(id, sessionToken);
        return "redirect:/panier";
    }
    @GetMapping("/supprimerPanier")
    public String supprimerPanierId(HttpServletRequest request,Model model) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        request.getSession(false).removeAttribute("sessiontToken");
        ClientPanier.supprimerPanier(sessionToken);
        return "redirect:/panier";
    }





}