package sn.uasz.api.users.service;

import sn.uasz.spi.users.model.Budget;

import javax.validation.Valid;
import java.util.List;

public interface BudgetService {
    void createBudget(@Valid Budget budget);
    void deleteBudgetById(Integer integer);

    Budget getBudgetById(Integer integer);
    void updateBudget(@Valid Budget budget);

    List<Budget> getAllBudget();

    List<Budget> getBudgetByNomDepartement(String budgetNomDepartement);
}
