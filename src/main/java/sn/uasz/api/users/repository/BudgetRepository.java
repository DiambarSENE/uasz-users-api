package sn.uasz.api.users.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import sn.uasz.api.users.model.BudgetDto;

import java.util.List;


@Repository
public interface BudgetRepository extends CrudRepository<BudgetDto, Integer> {

    BudgetDto findByid(Integer roleId);
    BudgetDto deleteBudgetById(Integer integer);
    List<BudgetDto> findByNomDepartement(String budgetNomDepartement);
}
