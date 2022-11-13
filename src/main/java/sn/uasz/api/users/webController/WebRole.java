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
public class WebRole {

    @Autowired
    private UserService userService;
    @Autowired
    private RoleService roleService;


//===================       Role             ===========================================================
    @GetMapping("/admin/add-new-role")
    public String createRole(Model model) {
        model.addAttribute("role", new Role());
        model.addAttribute("rolesList", roleService.getAllRole());
        return "/admin/add-new-role";
    }
    @GetMapping("/admin/list-role")
    public String listRole(Model model) {
        model.addAttribute("rolesList", roleService.getAllRole());
        model.addAttribute("tailleList", roleService.getAllRole().size());
        return "/admin/list-role";
    }
    @PostMapping("/createRole")
    public String CreateRole(@ModelAttribute Role role, Principal principal ) {
        //  if (principal == null){
        //    return "redirect:/connexion";
        // }else {
        //   String username = principal.getName();

        UserDto user = userService.findByEmail("d.sene2@gmail.com");
        role.setUserId(Math.toIntExact(user.getId()));
        roleService.addRole(role);
        return "redirect:/admin/add-new-role";
    }
    @GetMapping("/admin/deleteRole/{id}")
    public String deleteRole(@PathVariable("id") Integer id) {
        roleService.deleteRole(id);
        return "redirect:/admin/list-role";
    }
    @GetMapping("/admin/find-role/{id}")
    public String findRoleByNom(@PathVariable("id") int id, Model model) {
        model.addAttribute("roleId", roleService.getRoleById((long) id));
        return "/admin/detail-role";
    }
    @GetMapping("/admin/update-role/{id}")
    public String updateRole(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("roleId", roleService.getRoleById(Long.valueOf(id)));
        model.addAttribute("roles",  roleService.getAllRole());
        model.addAttribute("roleUpdate", new Role());
        return "/admin/update-role";
    }

    @PostMapping("/editRole")
    public String editRole(@ModelAttribute Role role) {
        roleService.addRole(role);
        return "redirect:/admin/add-new-role";
    }

 //===================   and     Role                    ===========================================================



}