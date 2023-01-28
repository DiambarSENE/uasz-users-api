package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.exception.UserNotExistsException;
import sn.uasz.api.users.mapper.BudgetMapper;
import sn.uasz.api.users.mapper.RoleMapper;
import sn.uasz.api.users.model.BudgetDto;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.repository.BudgetRepository;
import sn.uasz.api.users.repository.RoleRepository;
import sn.uasz.api.users.service.BudgetService;
import sn.uasz.spi.users.model.Budget;
import sn.uasz.spi.users.model.Role;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;


@Service
public class BudgetServiceImpl implements BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;
    @Autowired
    private BudgetMapper budgetMapper;

    @Override
    public void createBudget(Budget budget) {
        BudgetDto budgetDto = budgetMapper.mapToBudgetDto(budget);
        double somme = ((budgetDto.getBudgetMateriel() - budgetDto.getBudgetMaterielSpecifique())/budgetDto.getNombreDePersonne());
        budgetDto.setSommePourChaquePersonne(somme);
        budgetDto.setDateCreation(asString(new Date()));
        budgetRepository.save(budgetDto);
    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }

    @Override
    public void deleteBudgetById(Integer integer) {
        budgetRepository.deleteBudgetById(integer);
    }

    @Override
    public Budget getBudgetById(Integer integer) {
        BudgetDto budgetDto = budgetRepository.findByid(integer);
         return budgetMapper.mapToBudget(budgetDto);
    }

    @Override
    public void updateBudget(Budget budget) {
        BudgetDto budgetDto = budgetRepository.findByid(budget.getId());

        budgetDto.setBudgetMateriel(budget.getBudgetMateriel());
        budgetDto.setBudgetMaterielSpecifique(budget.getBudgetMaterielSpecifique());
        budgetDto.setNombreDePersonne(budget.getNombreDePersonne());
        double somme = ((budgetDto.getBudgetMateriel() - budgetDto.getBudgetMaterielSpecifique())/budgetDto.getNombreDePersonne());
        budgetDto.setSommePourChaquePersonne(somme);
        budgetDto.setDateCreation(asString(new Date()));
        //budgetDto.setUserId(budget.getUserId());
        //budgetDto.setNomDepartement(budget.getNomDepartement());
        budgetRepository.save(budgetDto);
    }

    @Override
    public List<Budget> getAllBudget() {
        List<BudgetDto> all = (List<BudgetDto>) budgetRepository.findAll();
        return budgetMapper.mapToBudgetList(all);
    }

    @Override
    public List<Budget> getBudgetByNomDepartement(String budgetNomDepartement) {
        List<BudgetDto> budgetDto = budgetRepository.findByNomDepartement(budgetNomDepartement);
        return budgetMapper.mapToBudgetList(budgetDto);
    }
}
