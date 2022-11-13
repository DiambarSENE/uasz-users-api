package sn.uasz.api.users.mapper;


import org.mapstruct.Mapper;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.spi.users.model.Role;

import java.util.List;
import java.util.Optional;


@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface RoleMapper {

    //@Mapping(target = "nom", source = "nom")
    //@Mapping(target = "description", source = "description")

    RoleDto mapToRoleDto(Role role);
    Role mapToRole(RoleDto roleDto);
    List<Role> mapToRoleList(List<RoleDto> all);
    List<RoleDto> mapToRoleListDto(List<Role> all);
}
