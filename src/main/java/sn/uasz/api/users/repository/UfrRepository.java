package sn.uasz.api.users.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.UfrDto;

@Repository
public interface UfrRepository extends CrudRepository<UfrDto,Integer> {
    @Query(value = "SELECT * FROM ufrs u WHERE u.nom = ?1",nativeQuery = true)
    UfrDto findByNom(String nom);

    UfrDto findByid(Integer ufrId);
}
