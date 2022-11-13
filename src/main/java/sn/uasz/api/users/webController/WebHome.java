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
    public String indexAdmin(Model model) throws Exception {
        model.addAttribute("nbrUser", userService.getAllUser().size());
        model.addAttribute("nbrDepartement", departementService.getAllDepartement().size());
        model.addAttribute("nbrUfr", ufrService.getAllUfr().size());
        model.addAttribute("nbrRole", roleService.getAllRole().size());
        return "/admin/index";
    }
    @GetMapping({"/chefDepartement/index", "/chefDepartement/"})
    public String chefDepartement(Model model) throws Exception {
        model.addAttribute("nbrCommande", ClientCommande.getCommandes().size());
        model.addAttribute("nbrUser", userService.getAllUser().size());
        model.addAttribute("nbrProduit", ClientProduct.getProducts().size());
        return "/chefDepartement/index";
    }
    @GetMapping({"/responsableMatiere/index", "/responsableMatiere/"})
    public String responsableMatiere(Model model) throws Exception {
        model.addAttribute("nbrCommande", ClientCommande.getCommandes().size());
        model.addAttribute("nbrUser", userService.getAllUser().size());
        model.addAttribute("nbrProduit", ClientProduct.getProducts().size());
        return "/responsableMatiere/index";
    }

    @GetMapping("/connexion")
    public String connexion(Model model,Principal principal) {
        String url="/connexion";
      //  return "/connexion";
        if (principal == null){
            return url;
        }else {
            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {

                if (role.getNom().equals("chef de departement")) {
                    url = "redirect:/chefDepartement/index";
                } else if (role.getNom().equals("enseignant")){
                    url = "redirect:/home";
                } else if (role.getNom().equals("secretaire")){
                    url = "redirect:/home";
                } else if (role.getNom().equals("responsable matiere")){
                    url = "redirect:/responsableMatiere/index";
                } else if (role.getNom().equals("admin")){
                    url = "redirect:/admin/";
                }
            }
        }
        return url;
    }


    @GetMapping({"/home", "/"})
    public String home(Model model,HttpServletRequest request) throws Exception {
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
        else {
            model.addAttribute("produits", ClientProduct.getProducts());
            model.addAttribute("panierSession", ClientPanier.getCartBySession(sessionToken));
            model.addAttribute("categorie",  ClientCategorie.geCategorie());

            List<Ufr> ufrs = ufrService.getAllUfr();
            List<Departement> departements = departementService.getAllDepartement();
            List<Role> roles = roleService.getAllRole();

            model.addAttribute("ufrs", ufrs);
            model.addAttribute("departements", departements);
            model.addAttribute("roles", roles);
            model.addAttribute("user", new User());
        }
        return "/home";
    }



}