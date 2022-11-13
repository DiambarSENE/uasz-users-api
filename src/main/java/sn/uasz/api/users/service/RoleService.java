package sn.uasz.api.users.service;

import sn.uasz.api.users.model.RoleDto;
import sn.uasz.spi.users.model.Departement;
import sn.uasz.spi.users.model.Role;
import sn.uasz.spi.users.model.Ufr;

import javax.validation.Valid;
import java.util.List;

public interface RoleService {
    void addRole(@Valid Role role);
    void deleteRole(Integer integer);
    List<Role> getAllRole();
    RoleDto getRoleByName(String roleName);
    void update(Role rol);
    Role getRoleById(Long roleId);
}
