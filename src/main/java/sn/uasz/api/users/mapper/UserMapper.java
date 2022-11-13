package sn.uasz.api.users.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.spi.users.model.User;

import java.util.List;
import java.util.Optional;


@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface UserMapper {

    //UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);


    /*
    @Mapping(target = "nom", source = "nom")
    @Mapping(target = "prenom", source = "prenom")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "matricule", source = "matricule")
    @Mapping(target = "telephone", source = "telephone")
    @Mapping(target = "password", source = "password")
    @Mapping(target = "ufr", source = "ufr")
    @Mapping(target = "departement", source = "departement")

     */
    //@Mapping(target = "roles", source = "roles")



   UserDto mapToUserDto(User user);
   User mapToUser(Optional<UserDto> userDto);
   List<UserDto> mapToUserDtoList(List<User> user);
   List<User> mapToUserList(List<UserDto> userDto);






}
