package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.client.ClientCommande;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.UserService;
import java.security.Principal;

@Slf4j
@Controller
public class WebStatus {

    @Autowired
    private UserService userService;

 /*=====================     Status                   ========================================================*/

    @GetMapping("/admin/list-status")
    public String listStatus(Model model , Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        model.addAttribute("nomAdmin", userEmail.getPrenom());
        model.addAttribute("statusList", ClientCommande.getAllStatus());
        model.addAttribute("tailleList", ClientCommande.getAllStatus().size());
        return "/admin/list-status";
    }
    @PostMapping("/createStatus")
    public String CreateStatus(@ModelAttribute Status status, Principal principal ,BindingResult result) throws Exception {
        ClientCommande.ajouterStatus(status);
        return "redirect:/admin/list-status";
    }
    @GetMapping("/admin/deleteStatus/{id}")
    public String deleteStatus(@PathVariable("id") Integer id, Principal principal) throws Exception {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto userEmail = userService.findByEmail(username);
        ClientCommande.supprimerStatus(id);
        return "redirect:/admin/list-status";
    }
    @GetMapping("/admin/update-status/{id}")
    @ResponseBody
    public Status updateStatus(@PathVariable("id") Integer id, Model model) throws Exception {
       return ClientCommande.getStatusById(id);
    }

    @PostMapping("/editStatus")
    public String editStatus(@ModelAttribute Status status) throws Exception {
        ClientCommande.modifierStatus(status);
        return "redirect:/admin/list-status";
    }
/*==============================      and  Status                ================================================*/
}