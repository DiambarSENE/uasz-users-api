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
public class WebStatus {

    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;
    @Autowired
    private RoleService roleService;

 /*=====================     Status                   ========================================================*/
    @GetMapping("/chefDepartement/add-new-status")
    public String createStatus(Model model) throws Exception {
        model.addAttribute("status", new Status());
        model.addAttribute("statusList", ClientCommande.getAllStatus());
        model.addAttribute("tailleList", ClientCommande.getAllStatus().size());
        return "/chefDepartement/add-new-status";
    }

    @GetMapping("/chefDepartement/list-status")
    public String listStatus(Model model) throws Exception {
        model.addAttribute("statusList", ClientCommande.getAllStatus());
        model.addAttribute("tailleList", ClientCommande.getAllStatus().size());
        return "/chefDepartement/list-status";
    }
    @PostMapping("/createStatus")
    public String CreateStatus(@ModelAttribute Status status, Principal principal ) throws Exception {
        //  if (principal == null){
        //    return "redirect:/connexion";
        // }else {
        ClientCommande.ajouterStatus(status);
        return "redirect:/chefDepartement/add-new-status";
    }
    @GetMapping("/chefDepartement/deleteStatus/{id}")
    public String deleteStatus(@PathVariable("id") Integer id) throws Exception {
        ClientCommande.supprimerStatus(id);
        return "redirect:/chefDepartement/list-status";
    }
    @GetMapping("/chefDepartement/update-status/{id}")
    public String updateStatus(@PathVariable("id") Integer id, Model model) throws Exception {
        model.addAttribute("statusId", ClientCommande.getStatusById(id));
        model.addAttribute("status",  ClientCommande.getAllStatus());
        model.addAttribute("statusUpdate", new Status());
        return "/chefDepartement/update-status";
    }

    @PostMapping("/editStatus")
    public String editStatus(@ModelAttribute Status status) throws Exception {
        ClientCommande.ajouterStatus(status);
        return "redirect:/chefDepartement/add-new-status";
    }
/*==============================      and  Status                ================================================*/
/*=====================     Status   responsableMatiere                ========================================================*/
@GetMapping("/responsableMatiere/add-new-status")
public String createStatusByres(Model model) throws Exception {
    model.addAttribute("status", new Status());
    model.addAttribute("statusList", ClientCommande.getAllStatus());
    model.addAttribute("tailleList", ClientCommande.getAllStatus().size());
    return "/responsableMatiere/add-new-status";
}

    @GetMapping("/responsableMatiere/list-status")
    public String listStatusByres(Model model) throws Exception {
        model.addAttribute("statusList", ClientCommande.getAllStatus());
        model.addAttribute("tailleList", ClientCommande.getAllStatus().size());
        return "/responsableMatiere/list-status";
    }
    @PostMapping("/createStatusByRes")
    public String CreateStatusByres(@ModelAttribute Status status, Principal principal ) throws Exception {
        //  if (principal == null){
        //    return "redirect:/connexion";
        // }else {
        ClientCommande.ajouterStatus(status);
        return "redirect:/responsableMatiere/add-new-status";
    }
    @GetMapping("/responsableMatiere/deleteStatus/{id}")
    public String deleteStatusByres(@PathVariable("id") Integer id) throws Exception {
        ClientCommande.supprimerStatus(id);
        return "redirect:/responsableMatiere/list-status";
    }
    @GetMapping("/responsableMatiere/update-status/{id}")
    public String updateStatusByres(@PathVariable("id") Integer id, Model model) throws Exception {
        model.addAttribute("statusId", ClientCommande.getStatusById(id));
        model.addAttribute("status",  ClientCommande.getAllStatus());
        model.addAttribute("statusUpdate", new Status());
        return "/responsableMatiere/update-status";
    }

    @PostMapping("/editStatusByRes")
    public String editStatusByres(@ModelAttribute Status status) throws Exception {
        ClientCommande.ajouterStatus(status);
        return "redirect:/responsableMatiere/add-new-status";
    }
    /*==============================      and  Status                ================================================*/

}