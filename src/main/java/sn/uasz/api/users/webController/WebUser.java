package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.User;

import java.security.Principal;
import java.util.Optional;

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

//====================================  admin ================================================================
    @GetMapping("/admin/list-user")
    public String listUtilisateurs(Model model,Principal principal) {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        String userEmail = userService.findByEmail(username).getPrenom();
        model.addAttribute("nomAdmin", userEmail);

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
    @PostMapping("/createUserByAdmin")
    public String createNewUserByAdmin(@ModelAttribute User user, BindingResult result, Model model) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("user", user);
                return "redirect:/admin/list-user";
            }
            UserDto user1 = userService.findByEmail(user.getEmail());
            if (user1 != null) {
                model.addAttribute("message", "adresse email deja utilise");
                return "redirect:/admin/list-user";
            }
            UserDto user2 = userService.findByMatricule(user.getMatricule());
            if (user2 != null) {
                model.addAttribute("message", "matricule deja utilise");
                return "redirect:/admin/list-user";
            }
            UserDto user3 = userService.findByTelephone(user.getTelephone());
            if (user3 != null) {
                model.addAttribute("message", "telephone deja utilise");
                return "redirect:/admin/list-user";
            }
            if (user.getPassword().equals(user.getRepeatPassword())) {
                userService.addUser(user);
                model.addAttribute("message", "inscription avec succes");
            } else {
                model.addAttribute("message", "mdp n'est pas identique");
                return "redirect:/admin/list-user";
            }

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("message", "inscription refuge erreur serveur");
        }
        return "redirect:/admin/list-user";
    }

    @GetMapping("/admin/update-user/{id}")
    @ResponseBody
    public Optional<UserDto> updateUser(@PathVariable("id") int id, Model model, Principal principal) {
        return userService.getUserById(id);
    }

    @PostMapping("/updateUser")
    public String user(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/admin/list-user";
    }
    @PostMapping("/updateProfileAdmin")
    public String updateProfileAdmin(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/admin/profile";
    }
    @PostMapping("/updateProfileChefDep")
    public String updateProfileChefDep(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/chefDepartement/profile";
    }
    @PostMapping("/updateProfileRespon")
    public String updateProfileRespon(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/responsableMatiere/profile";
    }


//==================================== AND admin =====================================================================
//====================================  User =====================================================================


    @GetMapping("/my_account")
    public String myAccount(Principal principal, Model model){
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto user = userService.findByEmail(username);
        model.addAttribute("userLog", user);
        model.addAttribute("ufrs", ufrService.getAllUfr());
        model.addAttribute("departements", departementService.getAllDepartement());
        model.addAttribute("userId", userService.getUserById(Math.toIntExact(user.getId())));
        model.addAttribute("roles", roleService.getAllRole());
        model.addAttribute("userUpdate", new User());
        return "/my_account";
    }
    @PostMapping("/editAccount")
    public String editAccount(@ModelAttribute User user) {
        userService.updateUser(user);
        return "redirect:/my_account";
    }
    @GetMapping({"/admin/profile","/chefDepartement/profile","/responsableMatiere/profile"})
    public String profile(Principal principal, Model model){
        String url="/connecter";
        if (principal == null){
            return url;
        }else {
            UserDto user = userService.findByEmail(principal.getName());
            for (RoleDto role : user.getRoles()){
                if (role.getNom().equals("responsable matiere")){
                    model.addAttribute("userLog", user);
                    model.addAttribute("nomResponsableMatiere", user.getPrenom());
                    model.addAttribute("ufrs", ufrService.getAllUfr());
                    model.addAttribute("departements", departementService.getAllDepartement());
                    model.addAttribute("roles",  roleService.getAllRole());

                    url = "/responsableMatiere/profile";
                } else if (role.getNom().equals("chef de departement")) {
                    model.addAttribute("userLog", user);
                    model.addAttribute("nomChefDepartement", user.getPrenom());
                    model.addAttribute("ufrs", ufrService.getAllUfr());
                    model.addAttribute("departements", departementService.getAllDepartement());
                    model.addAttribute("roles",  roleService.getAllRole());
                    url = "/chefDepartement/profile";
                }else if(role.getNom().equals("admin")) {
                    model.addAttribute("userLog", user);
                    model.addAttribute("nomAdmin", user.getPrenom());
                    model.addAttribute("ufrs", ufrService.getAllUfr());
                    model.addAttribute("departements", departementService.getAllDepartement());
                    model.addAttribute("roles",  roleService.getAllRole());
                    url = "/admin/profile";
                }
            }

        }
        return url;
    }

}