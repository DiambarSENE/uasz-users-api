package sn.uasz.api.users.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.UserDto;



@Repository
public interface UserRepository extends CrudRepository<UserDto, Long> {

    UserDto findByEmail(String email);
    UserDto findByMatricule(String matricule);

    UserDto findByTelephone(Integer matricule);

    UserDto findByid(Long id);



}
