
        package sn.uasz.api.users.webController;


        import lombok.extern.slf4j.Slf4j;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.stereotype.Controller;
        import org.springframework.ui.Model;
        import org.springframework.validation.BindingResult;
        import org.springframework.web.bind.annotation.*;
        import sn.uasz.api.users.model.*;
        import sn.uasz.api.users.service.RoleService;
        import sn.uasz.api.users.service.UserService;
        import sn.uasz.spi.users.model.Role;

        import javax.validation.Valid;
        import java.security.Principal;

@Slf4j
@Controller
public class WebRole {

    @Autowired
    private UserService userService;
    @Autowired
    private RoleService roleService;


    //===================       Role             ===========================================================
    @GetMapping("/admin/list-role")
    public String listRole(Model model,Principal principal) {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        String userEmail = userService.findByEmail(username).getPrenom();
        model.addAttribute("nomAdmin", userEmail);
        model.addAttribute("rolesList", roleService.getAllRole());
        model.addAttribute("tailleList", roleService.getAllRole().size());
        return "/admin/list-role";
    }

   @PostMapping("/createRole")
    public String CreateRole(@Valid @ModelAttribute("role") Role role, Principal principal, BindingResult bindingResult ) {
        if (principal == null){
            return "redirect:/connecter";
        }

        String username = principal.getName();

        UserDto user = userService.findByEmail(username);
        role.setUserId(Math.toIntExact(user.getId()));
       //if (bindingResult.hasErrors()){
       //  return "/admin/list-role";
       //}
        roleService.addRole(role);



        return "redirect:/admin/list-role";
    }

    @GetMapping("/admin/deleteRole/{id}")
    public String deleteRole(@PathVariable("id") Integer id) {
        roleService.deleteRole(id);
        return "redirect:/admin/list-role";
    }
    @GetMapping("/admin/find-role/{id}")
    @ResponseBody
    public Role findRoleByNom(@PathVariable("id") int id, Model model) {
        return roleService.getRoleById((long) id);
    }
    @GetMapping("/admin/updaterole")
    @ResponseBody
    public Role upRole(Integer id, Model model) {
        return roleService.getRoleById(Long.valueOf(id));
    }
    @PostMapping("/editRole")
    public String ediRole(@ModelAttribute Role role) {
        roleService.addRole(role);
        return "redirect:/admin/list-role";
    }

    //===================   and     Role                    ===========================================================



}