package sn.uasz.api.users.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.spi.users.RoleApi;
import sn.uasz.spi.users.RolesApi;
import sn.uasz.spi.users.model.Role;

import javax.validation.Valid;
import java.util.List;

@Validated
@Slf4j
@RestController
public class RoleController implements RoleApi, RolesApi {
    @Autowired
    private RoleService roleService;

    @PostMapping("/role/createRole")
    @Override
    public ResponseEntity<Void> createRole(@Valid Role role) {
        log.info("creation d'un nouveau role");
        //TODO: valider la ragle d'affaire

        roleService.addRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/role/delete/{integer}")
    @Override
    public ResponseEntity<Void> deleteRoleById(@PathVariable Integer integer) {
        roleService.deleteRole(integer);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/role/listeRole")
    @Override
    public ResponseEntity<List<Role>> getAllRoles() {
        log.info("retourne une liste de role");
        List<Role> l =  roleService.getAllRole();
        return new ResponseEntity<>(l,HttpStatus.OK);
    }
   // @GetMapping("/roleName/{nom}")
    @Override
    public ResponseEntity<List<Role>> getRoleByUserId(@PathVariable String s) {
        roleService.getRoleByName(s);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @PutMapping("/roles/{nom}")
    @Override
    public ResponseEntity<Void> updateRoleById(@PathVariable String s, @Valid Role role) {
        role.setNom(s);
        roleService.update(role);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
