package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.Departement;
import java.security.Principal;


@Slf4j
@Controller
public class WebDepartement {

    @Autowired
    private UserService userService;
    @Autowired
    private DepartementService departementService;

//===================       Departement                          ===========================================================

    @GetMapping("/admin/list-departement")
    public String listDepartement(Model model, Principal principal) {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto user = userService.findByEmail(username);
        model.addAttribute("nomAdmin", user.getPrenom());

        model.addAttribute("ListDepartement", departementService.getAllDepartement());
        model.addAttribute("tailleList", departementService.getAllDepartement().size());
        return "/admin/list-departement";
    }
    @PostMapping("/createDepart")
    public String CreateDepart(@ModelAttribute Departement departement, Principal principal) {
        if (principal == null){
            return "redirect:/connecter";
         }
         String username = principal.getName();

        UserDto user = userService.findByEmail(username);

        departement.setUserId(Math.toIntExact(user.getId()));
        departementService.createDepartement(departement);
        return "redirect:/admin/list-departement";
    }

    @GetMapping("/admin/deleteDepartement/{id}")
    public String deleteDepart(@PathVariable("id") Integer id, Principal principal) {
        if (principal == null){
            return "/connecter";
        }

        departementService.deleteDepartement(id);
        return "redirect:/admin/list-departement";
    }
    @GetMapping("/admin/update-departement/{id}")
    @ResponseBody
    public Departement updateDepart(@PathVariable Integer id, Model model) {
     return departementService.getDepartementById(id);
    }

    @PostMapping("/editDepartement")
    public String user(@ModelAttribute Departement departement) {
        departementService.createDepartement(departement);
        return "redirect:/admin/list-departement";
    }

   @GetMapping("/admin/find-departement/{id}")
   @ResponseBody
    public Departement findRoleByNom(@PathVariable("id") int id, Model model) {
         return departementService.getDepartementById(id);
    }


 //===================     and  Departement           ===========================================================

}