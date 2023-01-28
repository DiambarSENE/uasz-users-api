package sn.uasz.api.users.service.impl;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.exception.UserNotExistsException;
import sn.uasz.api.users.model.*;
import sn.uasz.api.users.repository.DepartementRepository;
import sn.uasz.api.users.repository.RoleRepository;
import sn.uasz.api.users.repository.UfrRepository;
import sn.uasz.api.users.repository.UserRepository;
import sn.uasz.api.users.mapper.UserMapper;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.User;


import javax.validation.Valid;
import java.text.SimpleDateFormat;
import java.util.*;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UfrRepository ufrRepository;
    @Autowired
    private DepartementRepository departementRepository;
    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    @Override
    public void addUser(@Valid User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        UserDto userDto = userMapper.mapToUserDto(user);

        UfrDto ufrDto = ufrRepository.findByNom(user.getUfrs());
        DepartementDto departementDto = departementRepository.findByNom(user.getDepartements());
        userDto.setUfr(ufrDto);
        userDto.setDepartement(departementDto);

        userDto.setRoles( addRoleToUser(user.getRole()) );

        userDto.setDateCreation(asString(new Date()));
        userRepository.save(userDto);

    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }
    private List<RoleDto> addRoleToUser(String roles) {
        String [] cates = roles.split(",");
        List<RoleDto> roleDto = new ArrayList<>();
        for (String nom : cates){
            RoleDto r = roleRepository.findByNom(nom);
            if (r.getNom().isEmpty()){
                throw new UserNotExistsException("Aucun user n'est disponible");
            }else {
                roleDto.add(r);
            }
        }
        return roleDto;
    }
    @Override
    public Optional<UserDto> getUserById(int userId) throws UserNotExistsException{
       Optional<UserDto> userDto = userRepository.findById(Long.valueOf(userId));
       //if(userDto.isEmpty())
          // throw new UserNotExistsException("Le User correspondant à l'id " + userId + " n'existe pas");
       return userDto;

    }

    @Override
    public void deleteUser(Integer userId) {
        userRepository.deleteById(Long.valueOf(userId));
        System.out.println("delete user by id: " + userId);
    }
    @Override
    public List<User> getAllUser() throws UserNotExistsException{
        List<UserDto> listUser  = (List<UserDto>) userRepository.findAll();
        List<User> users = userMapper.mapToUserList(listUser);
        if(listUser.isEmpty())
          throw new UserNotExistsException("Aucun user n'est disponible");
        return users;
    }
    @Override
    public void createUsersWithListInput(List<User> user) {
        for (User user1 : user) {
            user1.setPassword(passwordEncoder.encode(user1.getPassword()));
            UserDto userDto = userMapper.mapToUserDto(user1);
            userDto.setRoles( addRoleToUser(user1.getRole()) );
            userRepository.save(userDto);
        }
    }
    @Override
    public void createUsersWithArrayInput(List<User> listUser) {
        for (User user1 : listUser) {
            user1.setPassword(passwordEncoder.encode(user1.getPassword()));
            UserDto userDto = userMapper.mapToUserDto(user1);
            userDto.setRoles( addRoleToUser(user1.getRole()) );
            userRepository.save(userDto);
        }
    }
    @Override
    public String loginUser(String email, String pass )  {
        UserDto userDto = userRepository.findByEmail(email);
        if(passwordEncoder.matches(pass,userDto.getPassword())  && userDto.getEmail().equals(email)){
            return "login ok";
        }else{
            return "email ou password n'est pas valide";
        }
    }
    @Override
    public void logoutUser() {

    }
    @Override
    public UserDto findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    @Override
    public boolean isUniqueEmail(String email) {
        boolean isUniqueEmail = false;
        UserDto userEmail = userRepository.findByEmail(email);

        if (userEmail != null){
                isUniqueEmail = true;
        }
        return isUniqueEmail;
    }

    @Override
    public void updateUser(User user) {

        UserDto userDto = userRepository.findByid(user.getId());
        userDto.setNom(user.getNom());
        userDto.setPrenom(user.getPrenom());
        userDto.setMatricule(user.getMatricule());
        userDto.setTelephone(user.getTelephone());
        userDto.setEmail(user.getEmail());
        userDto.setDateCreation(asString(new Date()));

        if (user.getPassword().isEmpty()){
            userDto.setPassword(userDto.getPassword());
        } else {
            userDto.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        UfrDto ufrDto = ufrRepository.findByNom(user.getUfrs());
        if (ufrDto == null || userDto.getUfr() != null){
                ufrDto = ufrRepository.findByNom(userDto.getUfr().getNom());
                userDto.setUfr(ufrDto);
        }else {
            userDto.setUfr(ufrDto);
        }
        DepartementDto departementDto = departementRepository.findByNom(user.getDepartements()) ;
        if (departementDto == null || userDto.getDepartement() != null){
                departementDto = departementRepository.findByNom(userDto.getDepartement().getNom());
                userDto.setDepartement(departementDto);
        }else {
            departementDto = departementRepository.findByNom(user.getDepartements());
            userDto.setDepartement(departementDto);
        }
        if (user.getRole() != null){
            userDto.setRoles( addRoleToUser(user.getRole()) );
        }


        userRepository.save(userDto);
    }

    @Override
    public UserDto findByMatricule(String matricule) {
        return userRepository.findByMatricule(matricule);
    }
    @Override
    public UserDto findByTelephone(Integer telephone) {
        return userRepository.findByTelephone(telephone);
    }



}
