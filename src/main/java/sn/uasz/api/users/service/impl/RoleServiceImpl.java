package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.exception.UserNotExistsException;
import sn.uasz.api.users.mapper.RoleMapper;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.model.UfrDto;
import sn.uasz.api.users.repository.RoleRepository;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.spi.users.model.Role;
import sn.uasz.spi.users.model.Ufr;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private RoleMapper roleMapper;
    @Override
    public void addRole(@Valid Role role) {
        RoleDto roleDto = roleMapper.mapToRoleDto(role);
        System.out.println("mapper roleDto: " + roleDto.toString());
        roleDto.setDateCreation(String.valueOf(new Date()));
        roleRepository.save(roleDto);
    }

    @Override
    public void deleteRole(Integer integer) {
        roleRepository.deleteById(Long.valueOf(integer));
    }

    @Override
    public List<Role> getAllRole() {
        List<RoleDto> all = (List<RoleDto>) roleRepository.findAll();
        return roleMapper.mapToRoleList(all);
    }

    @Override
    public RoleDto getRoleByName(String roleName) {
        return roleRepository.findByNom(roleName);
    }

    @Override
    public void update(Role role) {
        RoleDto roleDto = roleMapper.mapToRoleDto(role);
        roleRepository.save(roleDto);
    }

    @Override
    public Role getRoleById(Long roleId) throws UserNotExistsException {
            RoleDto roleDto = roleRepository.findByid(roleId);
            //if(userDto.isEmpty())
            // throw new UserNotExistsException("Le User correspondant à l'id " + userId + " n'existe pas");
            return roleMapper.mapToRole(roleDto);
    }

}
