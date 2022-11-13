package sn.uasz.api.users.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.DepartementDto;

@Repository
public interface DepartementRepository extends CrudRepository<DepartementDto,Integer> {
    @Query(value = "SELECT * FROM departements d WHERE d.nom = ?1",nativeQuery = true)
    DepartementDto findByNom(String nom);

    DepartementDto findByid(Integer departementDto);
}
