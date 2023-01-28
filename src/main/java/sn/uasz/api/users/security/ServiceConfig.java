package sn.uasz.api.users.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.api.users.repository.UserRepository;

import java.util.stream.Collectors;

public class  ServiceConfig implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDto user = userRepository.findByEmail(username);
        if (user == null){
            throw new UsernameNotFoundException("adresse email n'existe pas");
        }
        return new User(
                user.getEmail(),
                user.getPassword(),
                user.getRoles()
                        .stream()
                        .map(role -> new SimpleGrantedAuthority(role.getNom())).collect(Collectors.toList()));
    }

}


