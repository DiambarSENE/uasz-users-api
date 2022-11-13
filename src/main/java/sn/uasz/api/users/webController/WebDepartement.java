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
public class WebDepartement {

    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;

//===================       Departement                          ===========================================================

    @GetMapping("/admin/add-new-departement")
    public String createUser(Model model) {
        model.addAttribute("departement", new Departement());
        List<Departement> departements = departementService.getAllDepartement();
        model.addAttribute("ListDepartement", departements);
        return "/admin/add-new-departement";
    }
    @GetMapping("/admin/list-departement")
    public String listDepartement(Model model) {
        model.addAttribute("ListDepartement", departementService.getAllDepartement());
        model.addAttribute("tailleList", departementService.getAllDepartement().size());
        return "/admin/list-departement";
    }
    @PostMapping("/createDepart")
    public String CreateDepart(@ModelAttribute Departement departement, Principal principal) {
        //  if (principal == null){
        //    return "redirect:/connexion";
        // }else {
        //   String username = principal.getName();

        UserDto user = userService.findByEmail("d.sene2@gmail.com");
        departement.setUserId(Math.toIntExact(user.getId()));
        //}
        departementService.createDepartement(departement);
        return "redirect:/admin/add-new-departement";
    }

    @GetMapping("/admin/deleteDepartement/{id}")
    public String deleteDepart(@PathVariable("id") Integer id) {
        departementService.deleteDepartement(id);
        return "redirect:/admin/list-departement";
    }
    @GetMapping("/admin/update-departement/{id}")
    public String updateDepart(@PathVariable Integer id, Model model) {
        Departement departement = departementService.getDepartementById(id);
        model.addAttribute("departementId" , departement);
        model.addAttribute("departements" , departementService.getAllDepartement());
        model.addAttribute("departementUpdate", new Departement());
        return "/admin/update-departement";
    }

    @PostMapping("/editDepartement")
    public String user(@ModelAttribute Departement departement) {
        departementService.createDepartement(departement);
        return "redirect:/admin/add-new-departement";
    }

   @GetMapping("/admin/find-departement/{id}")
    public String findRoleByNom(@PathVariable("id") int id, Model model) {
        model.addAttribute("departementId", departementService.getDepartementById(id));
        return "/admin/detail-departement";
    }


 //===================     and  Departement           ===========================================================



}