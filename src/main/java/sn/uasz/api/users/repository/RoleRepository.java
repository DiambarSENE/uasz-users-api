package sn.uasz.api.users.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.RoleDto;


import java.util.List;

@Repository
public interface RoleRepository extends CrudRepository<RoleDto, Long> {

    //@Query(value = "SELECT r FROM RoleDto r WHERE r.name = ?1")
    @Query(value = "SELECT * FROM roles r WHERE r.nom = ?1",nativeQuery = true)
    RoleDto findByNom(String roles);

    @Query(value = "SELECT * FROM roles r WHERE r.nom = ?1",nativeQuery = true)
    RoleDto findByNames(String roles);

    RoleDto findByid(Long roleId);
}
