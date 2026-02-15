package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.mapper.BudgetMapper;
import sn.uasz.api.users.model.BudgetDto;
import sn.uasz.api.users.repository.BudgetRepository;
import sn.uasz.api.users.service.BudgetService;
import sn.uasz.spi.users.model.Budget;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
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
        if (budget.getActive() == null){
            budgetDto.setActive(false);
        }
        budgetRepository.save(budgetDto);
    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }

    @Override
    public void deleteBudgetById(Integer integer) {
        budgetRepository.deleteById(integer);
    }

    @Override
    public Budget getBudgetById(Integer integer) {
        BudgetDto budgetDto = budgetRepository.findByid(integer);
        double sommeArrondi = Math.round(budgetDto.getSommePourChaquePersonne() * 100.0) / 100.0;
        budgetDto.setSommePourChaquePersonne(sommeArrondi);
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

        if (budget.getActive() == null && budgetDto.getActive() != null){
            budgetDto.setActive(budgetDto.getActive());
        }else {
            budgetDto.setActive(budget.getActive());
        }
        budgetDto.setActive(budget.getActive());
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
        List<BudgetDto> budgetDto2 = new ArrayList<>();
        for (BudgetDto budgetDto1 : budgetDto){
            double sommeArrondi = Math.round(budgetDto1.getSommePourChaquePersonne() * 100.0) / 100.0;
            budgetDto1.setSommePourChaquePersonne(sommeArrondi);
            budgetDto2.add(budgetDto1);
        }
        return budgetMapper.mapToBudgetList(budgetDto2);
    }
}
