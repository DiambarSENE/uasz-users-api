package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.client.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.*;
import sn.uasz.spi.users.model.User;

import javax.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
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
    @Autowired
    private BudgetService budgetService;


    @PostMapping("/deleteToCart")
    public String deleteToPanier(@RequestParam(name = "quantity", defaultValue = "1") int quantity, HttpServletRequest request, Model model,
                                 @RequestParam("id") int idProduit, double prixUnitaire) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        model.addAttribute("panierSession",ClientPanier.getCartBySession(sessionToken));

        int q = quantity;

            for (Ligne ligne :  ClientPanier.getCartBySession(sessionToken).getLignes()){
                if (ligne.getProd() == idProduit && ligne.getQuantite() >= 1 ){
                    q = 1;
                   ClientPanier.addToExistingCartProductId(q*(-1), sessionToken, idProduit,prixUnitaire);
                   if (ligne.getQuantite() == 1){
                       ClientPanier.supprimerLigne(ligne.id, sessionToken);
                   }
                   Panier panier =  ClientPanier.getCartBySession(sessionToken);
                    if (panier.getTotal()==0){
                        request.getSession(false).removeAttribute("sessiontToken");
                        ClientPanier.supprimerPanier(sessionToken);
                    }

                }
                else {
                    return "redirect:/home";
                }
            }

        return "redirect:/home";

    }
    @CrossOrigin(origins = "*")
    @PostMapping("/addToCart")
    public String addToCart(@RequestParam(name = "quantity", defaultValue = "1") int quantity, HttpServletRequest request, Model model,
                            @RequestParam("id") int idProduit, double prixUnitaire) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");

        int q = quantity;
       if (sessionToken == null) {
            sessionToken = UUID.randomUUID().toString();
            request.getSession().setAttribute("sessiontToken", sessionToken);
            ClientPanier.ajouterProduitDansLePanier(quantity, sessionToken, idProduit,prixUnitaire);
        }else {
                Panier panier =  ClientPanier.getCartBySession(sessionToken);
                if (panier.getTotal() != 0.0){
                   for (Ligne ligne :  ClientPanier.getCartBySession(sessionToken).getLignes()){
                       if (ligne.getProd() == idProduit && ((ligne.getQuantite() + quantity) < 41) ){
                           ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                           break;
                       }else if (ligne.getProd() != idProduit && ((ligne.getQuantite() + quantity) < 41) ){
                           ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                           break;
                       }
                   }
                }else {
                    ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                }

           }
        return "redirect:/home";

    }
    @PostMapping("/addToPanier")
    public String addToPanier(@RequestParam(name = "quantity", defaultValue = "1") int quantity, HttpServletRequest request, Model model,
                            @RequestParam("id") int idProduit, double prixUnitaire ) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        int q = quantity;
        if (sessionToken == null ) {
            sessionToken = UUID.randomUUID().toString();
            request.getSession().setAttribute("sessiontToken", sessionToken);
            ClientPanier.ajouterProduitDansLePanier(quantity, sessionToken, idProduit,prixUnitaire);
        } else {
            for (Ligne ligne :  ClientPanier.getCartBySession(sessionToken).getLignes()){
                if (ligne.getProd() == idProduit && ((ligne.getQuantite() + quantity) < 41) ){
                    ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                    break;
                }else if (ligne.getProd() != idProduit && ((ligne.getQuantite() + quantity) < 41) ){
                    ClientPanier.addToExistingCartProductId(quantity, sessionToken, idProduit,prixUnitaire);
                    break;
                }
            }
        }
        return "redirect:" + request.getHeader("Referer");

    }
    @GetMapping("/cart")
    public String cart(Model model, HttpServletRequest request, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (principal != null) {
            String username = principal.getName();
            UserDto userEmail = userService.findByEmail(username);
            model.addAttribute("userLogin", userEmail.getPrenom());
            model.addAttribute("produits", ClientProduct.getAllProducts());
            model.addAttribute("categorie", ClientCategorie.geCategorie());
            model.addAttribute("listRole", userEmail.getRoles());

            if (sessionToken == null){
                model.addAttribute("panierSession", new Panier());
            }
            else {
                List<Product> produits = new ArrayList<>();
                Product product;
                for (Ligne ligne : ClientPanier.getCartBySession(sessionToken).getLignes()) {
                    product = ClientProduct.getProductbyid(ligne.getProd());
                    produits.add(product);
                }
                Panier panier = ClientPanier.getCartBySession(sessionToken);
                model.addAttribute("produit", produits);
                model.addAttribute("panierSession", panier);
                model.addAttribute("budgetAllouer", budgetService.getBudgetByNomDepartement(userEmail.getDepartement().getNom()));

                double somme = 0.0;
                List<Commande> commande = ClientCommande.getCommandeByUser(userEmail.getEmail());
                for (Commande commande1 : commande){
                    somme += commande1.getPanier().getTotal();
                }
                somme += panier.getTotal();
                model.addAttribute("sommes",somme);

            }
          //} else {
          //  return "/error/403";
        //}
    //}
        }else if(sessionToken == null) {
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("produits", ClientProduct.getAllProducts());
            model.addAttribute("categorie",  ClientCategorie.geCategorie());

            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());

        }else {
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());

            List<Product> produits = new ArrayList<>();
            Product product;
            for (Ligne ligne : ClientPanier.getCartBySession(sessionToken).getLignes()) {
                product = ClientProduct.getProductbyid(ligne.getProd());
                produits.add(product);
            }
            model.addAttribute("produit", produits);
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

        }
        return "/cart";
    }
    /*@GetMapping("/panier")
    public String showCartView(HttpServletRequest request, Model model, Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        if (principal != null) {
            //for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {
               // if (role.getNom().equals("enseignant") || role.getNom().equals("secretaire") || role.getNom().equals("chef de departement")) {
                    String username = principal.getName();
                    UserDto userEmail = userService.findByEmail(username);
                    model.addAttribute("userLogin", userEmail.getPrenom());

                    if (sessionToken == null){
                        model.addAttribute("panierSession", new Panier());
                    }
                    // if (ClientPanier.getCartBySession(sessionToken) != null && ClientPanier.getCartBySession(sessionToken).getIdUser() == 0){
                      //  model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                    //}
                    else {
                        List<Product> produits = new ArrayList<>();
                        Product product;
                        for (Ligne ligne : ClientPanier.getCartBySession(sessionToken).getLignes()) {
                            product = ClientProduct.getProductbyid(ligne.getProd());
                            produits.add(product);
                        }
                        model.addAttribute("produit", produits);
                        model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                        model.addAttribute("budgetAllouer", budgetService.getBudgetByNomDepartement(userEmail.getDepartement().getNom()));
                    }
                //} else {
                  //  return "/error/403";
               // }
           // }
        } else if (sessionToken == null){
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());

        } else {
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());

            List<Product> produits = new ArrayList<>();
            Product product;
            for (Ligne ligne : ClientPanier.getCartBySession(sessionToken).getLignes()) {
                product = ClientProduct.getProductbyid(ligne.getProd());
                produits.add(product);
            }
            model.addAttribute("produit", produits);
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));

        }

        return "/cart";
    }
*/
    @GetMapping("/supprimerLigne/{id}")
    public String supprimerLigneId(@PathVariable("id") int id, HttpServletRequest request) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        ClientPanier.supprimerLigne(id, sessionToken);

        if (ClientPanier.getCartBySession(sessionToken).getTotal()==0){
            request.getSession(false).removeAttribute("sessiontToken");
            ClientPanier.supprimerPanier(sessionToken);
        }
        return "redirect:/cart";
    }
    @GetMapping("/supprimerPanier")
    public String supprimerPanierId(HttpServletRequest request,Model model) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        request.getSession(false).removeAttribute("sessiontToken");
        ClientPanier.supprimerPanier(sessionToken);
        return "redirect:/cart";
    }






}