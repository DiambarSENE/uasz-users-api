package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.exception.UserNotExistsException;
import sn.uasz.api.users.mapper.RoleMapper;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.repository.RoleRepository;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.spi.users.model.Role;

import javax.validation.Valid;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;


@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private RoleMapper roleMapper;
    @Override
    public void addRole(@Valid Role role) {
        role.setNom(role.getNom().toLowerCase());
        RoleDto roleDto = roleMapper.mapToRoleDto(role);
        roleDto.setDateCreation(asString(new Date()));
        roleDto.setNom(roleDto.getNom());
        roleRepository.save(roleDto);
    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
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
        roleDto.setNom(role.getNom().toLowerCase());
        roleDto.setDateCreation(asString(new Date()));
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
