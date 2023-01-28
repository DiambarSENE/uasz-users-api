package sn.uasz.api.users.webController;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.service.UserService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.security.Principal;

@Slf4j
@Controller
public class WebConnexion {

    @Autowired
    private UserService userService;

    @GetMapping("/connecter")
    public String connexion(Model model, Principal principal) {
        String url="/connecter";

        if (principal == null){
            return url;
        }else {
            for (RoleDto role : userService.findByEmail(principal.getName()).getRoles()) {

                if (role.getNom().equals("chef de departement")) {
                    url = "redirect:/chefDepartement/index";
                } else if (role.getNom().equals("enseignant") || role.getNom().equals("secretaire")){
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
    @GetMapping("/logout")
    public String logOutAndRedirectToLoginPage(Authentication authentication, HttpServletRequest request,
                                               HttpServletResponse response) {
        if (authentication != null) {
            new SecurityContextLogoutHandler().logout(request, response, authentication);
        }
        return "redirect:/connecter?logout=true";
    }

}
