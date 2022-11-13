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
public class WebUfr {


    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;

  //===================       Ufr                          ===========================================================
    @GetMapping("/admin/add-new-ufr")
    public String createUfr(Model model) {
        model.addAttribute("ufr", new Ufr());
        model.addAttribute("ufrsList", ufrService.getAllUfr());
        return "/admin/add-new-ufr";
    }
    @GetMapping("/admin/list-ufr")
    public String listUfr(Model model) {
        model.addAttribute("ufrsList", ufrService.getAllUfr());
        model.addAttribute("tailleList", ufrService.getAllUfr().size());
        return "/admin/list-ufr";
    }
    @PostMapping("/createUfr")
    public String CreateUfr(@ModelAttribute Ufr ufr, Principal principal,Model model ) {
        //  if (principal == null){
        //    return "redirect:/connexion";
        // }else {
        //   String username = principal.getName();

        UserDto user = userService.findByEmail("d.sene2@gmail.com");
        ufr.setUserId(Math.toIntExact(user.getId()));
        ufrService.createUfr(ufr);
        model.addAttribute("message","ufr ajouter avec success");
        // }
        return "/admin/add-new-ufr";
    }
    @GetMapping("/admin/deleteUfr/{id}")
    public String deleteUfr(@PathVariable("id") Integer id) {
        ufrService.deleteUfr(id);
        return "redirect:/admin/list-ufr";
    }

    @GetMapping("/admin/update-ufr/{id}")
    public String updateUfr(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("ufr", ufrService.getUfrById(id));
        model.addAttribute("ufrs", ufrService.getAllUfr());
        model.addAttribute("ufrUpdate", new Ufr());
        return "/admin/update-ufr";
    }

    @PostMapping("/editUfr")
    public String editufr(@ModelAttribute Ufr ufr) {
        ufrService.createUfr(ufr);
        return "redirect:/admin/list-ufr";
    }
    @GetMapping("/admin/find-ufr/{id}")
    public String findUfrById(@PathVariable("id") int id, Model model) {
        model.addAttribute("ufrId", ufrService.getUfrById(id));
        return "/admin/detail-ufr";
    }

//===================   and     Ufr                    ===========================================================
}