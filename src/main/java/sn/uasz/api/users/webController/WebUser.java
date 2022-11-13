package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import sn.uasz.api.users.client.ClientCategorie;
import sn.uasz.api.users.client.ClientCommande;
import sn.uasz.api.users.client.ClientPanier;
import sn.uasz.api.users.client.ClientProduct;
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
public class WebUser {

    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;

//====================================  User ================================================================
    @GetMapping("/admin/list-user")
    public String listUtilisateurs(Model model) {
        model.addAttribute("ufrs", ufrService.getAllUfr());
        model.addAttribute("departements", departementService.getAllDepartement());
        model.addAttribute("roles",  roleService.getAllRole());
        model.addAttribute("users", userService.getAllUser());
        model.addAttribute("nbrUser", userService.getAllUser().size());
        return "/admin/list-user";

    }

    @GetMapping("/admin/deleteUser/{id}")
    public String deleteUser(@PathVariable("id") Integer id) {
        userService.deleteUser(id);
        return "redirect:/admin/list-user";
    }
  @GetMapping("/inscript")
    public String inscript(Model model) {
        List<Ufr> ufrs = ufrService.getAllUfr();
        List<Departement> departements = departementService.getAllDepartement();
        List<Role> roles = roleService.getAllRole();

        model.addAttribute("ufrs", ufrs);
        model.addAttribute("departements", departements);
        model.addAttribute("roles", roles);
        model.addAttribute("user", new User());
        return "/inscript";
    }
    @GetMapping("/admin/add-new-user")
    public String addNewUser(Model model) {
        List<Ufr> ufrs = ufrService.getAllUfr();
        List<Departement> departements = departementService.getAllDepartement();
        List<Role> roles = roleService.getAllRole();

        model.addAttribute("ufrs", ufrs);
        model.addAttribute("departements", departements);
        model.addAttribute("roles", roles);
        model.addAttribute("user", new User());
        return "/admin/add-new-user";
    }

    @PostMapping("/createUser")
    public String createNewUser(@ModelAttribute User user, BindingResult result, Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("user", user);
                return "redirect:/home";
            }
            UserDto user1 = userService.findByEmail(user.getEmail());
            if (user1 != null) {
                model.addAttribute("message", "adresse email deja utilise");
                return "redirect:/home";
            }
            UserDto user2 = userService.findByMatricule(user.getMatricule());
            if (user2 != null) {
                model.addAttribute("message", "matricule deja utilise");
                return "redirect:/home";
            }
            UserDto user3 = userService.findByTelephone(user.getTelephone());
            if (user3 != null) {
                model.addAttribute("message", "telephone deja utilise");
                return "redirect:/home";
            }
            if (user.getPassword().equals(user.getRepeatPassword())) {
                userService.addUser(user);
                model.addAttribute("message", "inscription avec succes");
            } else {
                model.addAttribute("message", "mdp n'est pas identique");
                return "redirect:/home";
            }

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("message", "inscription refuge erreur serveur");
        }
        return "redirect:/home";
    }

    @GetMapping("/admin/update-user/{id}")
    public String updateUser(@PathVariable("id") int id, Model model) {
        Optional<UserDto> user = userService.getUserById(id);
        model.addAttribute("userId", user);
        model.addAttribute("userUpdate", new User());

        List<User> users = userService.getAllUser();
        List<Ufr> ufrs = ufrService.getAllUfr();
        List<Departement> departements = departementService.getAllDepartement();
        List<Role> roles = roleService.getAllRole();

        model.addAttribute("ufrs", ufrs);
        model.addAttribute("departements", departements);
        model.addAttribute("roles", roles);
        model.addAttribute("users", users);

        return "/admin/update-user";
    }

    @PostMapping("/editUser")
    public String user(@ModelAttribute User user) {
        userService.addUser(user);
        return "redirect:/admin/list-user";
    }

    @GetMapping("/admin/authentification-connexion")
    public String authentificationConnexion(Model model) {
        return "/admin/authentification-connexion";

    }
    @GetMapping("/admin/authentification-inscription")
    public String authentificationInscription(Model model) {
        return "/admin/authentification-inscription";

    }

//==================================== AND User =====================================================================



}