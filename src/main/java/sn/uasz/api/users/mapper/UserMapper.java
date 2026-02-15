package sn.uasz.api.users.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.api.users.utils.DateMapper;
import sn.uasz.spi.users.model.User;

import java.util.List;



@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated",uses = DateMapper.class)
public interface UserMapper {


   UserDto mapToUserDto(User user);
    User mapToUser(UserDto user);
  List<User> mapToUserList(List<UserDto> userDto);





}
