package sn.uasz.api.users.mapper;


import org.mapstruct.Mapper;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.utils.DateMapper;
import sn.uasz.spi.users.model.Role;

import java.util.List;



@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated",uses = DateMapper.class)
public interface RoleMapper {

    RoleDto mapToRoleDto(Role role);
    Role mapToRole(RoleDto roleDto);
    List<Role> mapToRoleList(List<RoleDto> all);

}
