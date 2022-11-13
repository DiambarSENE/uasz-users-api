package sn.uasz.api.users.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.spi.users.model.User;

import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepository extends CrudRepository<UserDto, Long> {
    //Optional<UserDto> findById(Long id);

    UserDto findByEmail(String email);
    UserDto findByMatricule(String matricule);

    UserDto findByTelephone(Integer matricule);
    //UserDto findById(Integer matricule);

    // @Query("SELECT * FROM Users u LEFT JOIN u.roles role WHERE role.id = ?1")
    // List<User> findUserByRole(int role);

    //String email(String email);



}
