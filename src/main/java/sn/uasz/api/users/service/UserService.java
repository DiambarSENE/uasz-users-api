package sn.uasz.api.users.service;


import sn.uasz.api.users.model.UserDto;
import sn.uasz.spi.users.model.User;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;


public interface UserService {

    void addUser(@Valid User user);
    Optional<UserDto> getUserById(int userId);
    void deleteUser(Integer integer);
    List<User> getAllUser();
    void updateUser(User user);
    void createUsersWithListInput(List<User> users);
    void createUsersWithArrayInput(List<User> users);
    String loginUser(String email, String pass);
    void logoutUser();
    //UserDto findById(Integer userId);
    UserDto findByEmail(String email);
    //String email(String email);
    UserDto findByMatricule(String matricule);
    UserDto findByTelephone(Integer telephone);


}
