package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import sn.uasz.api.users.client.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.User;

import javax.servlet.http.HttpServletRequest;
import java.security.Principal;
import java.util.*;

@Slf4j
@Controller
public class WebHome {
    @Autowired
    private UfrService ufrService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;
    @Autowired
    private UserService userService;


    @GetMapping({"/admin/index", "/admin/"})
    public String indexAdmin(Model model,Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        String userEmail = userService.findByEmail(username).getPrenom();
        model.addAttribute("nomAdmin", userEmail);

        model.addAttribute("nbrUser", userService.getAllUser().size());
        model.addAttribute("nbrDepartement", departementService.getAllDepartement().size());
        model.addAttribute("nbrUfr", ufrService.getAllUfr().size());
        model.addAttribute("nbrRole", roleService.getAllRole().size());
        model.addAttribute("nbrStatus", ClientCommande.getAllStatus().size());

        return "/admin/index";
    }
    @GetMapping({"/chefDepartement/index", "/chefDepartement/"})
    public String chefDepartement(Model model, Principal principal) throws Exception {

        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomChefDepartement", userEmail.getPrenom());

        List<Commande> commandes = ClientCommande.getCommandes();
        List<Commande> commandeList = new ArrayList<>();
        List<Commande> commandeSpecifique = new ArrayList<>();
        for (Commande commande : commandes){
            if (commande.getDepartement().equals(userEmail.getDepartement().getNom())){
                if (commande.getSpecifique() == null){
                    commandeList.add(commande);
                }else {
                    commandeSpecifique.add(commande);
                }

            }
        }
        model.addAttribute("nbrCommande", commandeList.size());
        model.addAttribute("commandeSpecifique", commandeSpecifique.size());
        model.addAttribute("nbrStatus", ClientCommande.getAllStatus().size());
        return "/chefDepartement/index";
    }
    @GetMapping({"/responsableMatiere/index", "/responsableMatiere/"})
    public String responsableMatiere(Model model, Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomResponsableMatiere", userEmail.getPrenom());

        List<Commande> commandes = ClientCommande.getCommandes();
        List<Commande> commandeList = new ArrayList<>();
        for (Commande commande : commandes){
            if (commande.getStatus().getNom().contains("confirmer")){
                commandeList.add(commande);
            }
        }

        model.addAttribute("nbrCommande", commandeList.size());

        model.addAttribute("nbrUser", userService.getAllUser().size());
        model.addAttribute("nbrProduit", ClientProduct.getAllProducts().size());
        model.addAttribute("nbrCategorie", ClientCategorie.geCategorie().size());
        model.addAttribute("nbrStatus", ClientCommande.getAllStatus().size());
        model.addAttribute("nbrPanierNonValide", ClientPanier.getPanierNonValide().size());

        return "/responsableMatiere/index";
    }
    @CrossOrigin(origins = "*")
    @GetMapping({"/home", "/"})
    public String home(Model model,
             Pageable pageable,
           HttpServletRequest request,@RequestParam(name = "motCle", defaultValue = "") String motCle,Principal principal) throws Exception {
        String sessionToken = (String) request.getSession(true).getAttribute("sessiontToken");
        model.addAttribute("principale", principal);
        if (principal != null) {
            String username = principal.getName();
            UserDto userEmail = userService.findByEmail(username);
            model.addAttribute("userLogin", userEmail.getPrenom());

            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {
            if (role.getNom().equals("chef de departement")) {
                List<Product> pageProduit;
                int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                if (!motCle.isEmpty()) {
                    pageProduit = ClientProduct.getProductbyNomLike(motCle);

                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }else {
                    pageProduit = ClientProduct.getAllProducts();

                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }
                model.addAttribute("currentPage", pageable.getPageNumber());
                model.addAttribute("size", pageable.getPageSize());
                if (sessionToken == null) {
                    model.addAttribute("panierSession", new Panier());
                } else {
                    model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                }
                model.addAttribute("categorie", ClientCategorie.geCategorie());
            }else {
                List<Product> pageProduit = new ArrayList<>();
                int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
                if (!motCle.isEmpty()) {

                    List<Product> produit = ClientProduct.getProductbyNomLike(motCle);
                        for (Product product : produit) {
                            if (product.getArchive()) {
                                pageProduit.add(product);
                            }
                        }

                        if (startOfPage > pageProduit.size()) {
                            Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                            model.addAttribute("produits", pages);
                            model.addAttribute("pages", new int[pages.getTotalPages()]);
                        }

                        int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                        Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);

                }else {
                    pageProduit = ClientProduct.getAllProductsArchive();

                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }
                model.addAttribute("currentPage", pageable.getPageNumber());
                model.addAttribute("size", pageable.getPageSize());
                if (sessionToken == null) {
                    model.addAttribute("panierSession", new Panier());
                } else {
                    model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
                }
                model.addAttribute("categorie", ClientCategorie.geCategorieArchive());
            }
            }


        } else if (sessionToken == null) {
            List<Product> pageProduit = new ArrayList<>();
            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            if (!motCle.isEmpty()) {
                List<Product> produit = ClientProduct.getProductbyNomLike(motCle);

                    for (Product product : produit) {
                        if (product.getArchive()) {
                            pageProduit.add(product);
                        }
                    }
                    //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                    //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                    if (startOfPage > pageProduit.size()) {
                        Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                        model.addAttribute("produits", pages);
                        model.addAttribute("pages", new int[pages.getTotalPages()]);
                    }

                    int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                    //log.info("startOfPage---------------"+startOfPage);
                    //log.info("endOfPage---------------"+endOfPage);
                    Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);

            }else {
                pageProduit = ClientProduct.getAllProductsArchive();

                //log.info("----------pageable.getPageNumber()---------"+ pageable.getPageNumber());
                //log.info("----------pageable.getPageSize()-----------"+pageable.getPageSize());
                if (startOfPage > pageProduit.size()) {
                    Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }

                int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());
                //log.info("startOfPage---------------"+startOfPage);
                //log.info("endOfPage---------------"+endOfPage);
                Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int[pages.getTotalPages()]);

            }
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("panierSession", new Panier());
            model.addAttribute("categorie", ClientCategorie.geCategorieArchive());
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());

        } else {
            List<Product> pageProduit = new ArrayList<>();
            int startOfPage = pageable.getPageNumber() * pageable.getPageSize();
            if (!motCle.isEmpty()) {
                List<Product> produit = ClientProduct.getProductbyNomLike(motCle);
                for (Product product : produit) {
                    if (product.getArchive()) {
                        pageProduit.add(product);
                    }
                }

                if (startOfPage > pageProduit.size()) {
                    Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }

                int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int[pages.getTotalPages()]);

            }else {
                pageProduit = ClientProduct.getAllProductsArchive();

                if (startOfPage > pageProduit.size()) {
                    Page<Product> pages = new PageImpl<>(new ArrayList<>(), pageable, 0);
                    model.addAttribute("produits", pages);
                    model.addAttribute("pages", new int[pages.getTotalPages()]);
                }

                int endOfPage = Math.min(startOfPage + pageable.getPageSize(), pageProduit.size());

                Page<Product> pages = new PageImpl<>(pageProduit.subList(startOfPage, endOfPage), pageable, pageProduit.size());

                model.addAttribute("produits", pages);
                model.addAttribute("pages", new int[pages.getTotalPages()]);

            }
            model.addAttribute("currentPage", pageable.getPageNumber());
            model.addAttribute("size", pageable.getPageSize());
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
            model.addAttribute("categorie", ClientCategorie.geCategorieArchive());
            model.addAttribute("ufrs", ufrService.getAllUfr());
            model.addAttribute("departements", departementService.getAllDepartement());
            model.addAttribute("roles", roleService.getAllRole());
            model.addAttribute("user", new User());
        }
    return "/home";
    }


}