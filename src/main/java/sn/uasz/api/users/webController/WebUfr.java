package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.Ufr;
import java.security.Principal;
import java.util.List;

@Slf4j
@Controller
public class WebUfr {


    @Autowired
    private UfrService ufrService;
    @Autowired
    private UserService userService;

  //===================       Ufr                          ===========================================================
    @GetMapping("/admin/list-ufr")
    public String listUfr(Model model, Principal principal) {
        if (principal == null){
          return "/connecter";
        }
        String username = principal.getName();
        UserDto user = userService.findByEmail(username);
        model.addAttribute("nomAdmin", user.getPrenom());

        model.addAttribute("ufrsList", ufrService.getAllUfr());
        return "/admin/list-ufr";
    }
    @GetMapping("/list-ufr")
    public List<Ufr> listUfrs(Model model) {
        return ufrService.getAllUfr();
    }
    @PostMapping("/createUfr")
    public String CreateUfr(@ModelAttribute Ufr ufr, Principal principal,Model model,BindingResult result ) {

        String username = principal.getName();
        UserDto user = userService.findByEmail(username);
        ufr.setUserId(Math.toIntExact(user.getId()));
        ufrService.createUfr(ufr);
        //model.addAttribute("success","ufr ajouter avec success");
        return "redirect:/admin/list-ufr";
    }
    @GetMapping("/admin/deleteUfr/{id}")
    public String deleteUfr(@PathVariable("id") Integer id) {
        ufrService.deleteUfr(id);
        return "redirect:/admin/list-ufr";
    }

    @GetMapping("/admin/update-ufr/{id}")
    @ResponseBody
    public Ufr updateUfr(@PathVariable("id") Integer id, Model model, Principal principal) {
        return ufrService.getUfrById(id);
    }

    @PostMapping("/editUfr")
    public String editufr(@ModelAttribute Ufr ufr) {
        ufrService.createUfr(ufr);
        return "redirect:/admin/list-ufr";
    }
    @GetMapping("/admin/find-ufr/{id}")
    @ResponseBody
    public Ufr findUfrById(@PathVariable("id") int id, Model model) {
       return ufrService.getUfrById(id);

    }

//===================   and     Ufr                    ===========================================================
}