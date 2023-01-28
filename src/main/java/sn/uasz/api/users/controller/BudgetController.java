package sn.uasz.api.users.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.service.BudgetService;
import sn.uasz.api.users.service.RoleService;
import sn.uasz.spi.users.BudgetApi;
import sn.uasz.spi.users.BudgetsApi;
import sn.uasz.spi.users.RoleApi;
import sn.uasz.spi.users.RolesApi;
import sn.uasz.spi.users.model.Budget;
import sn.uasz.spi.users.model.Role;

import javax.validation.Valid;
import java.util.List;

@Validated
@Slf4j
@RestController
public class BudgetController implements BudgetApi, BudgetsApi {
    @Autowired
    private BudgetService budgetService;

    @PostMapping("/creatBudget")
    @Override
    public ResponseEntity<Void> createBudget(@Valid Budget budget) {
        budgetService.createBudget(budget);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @DeleteMapping("/budgetDelete/{integer}")
    @Override
    public ResponseEntity<Void> deleteBudgetById(@PathVariable Integer integer) {
        budgetService.deleteBudgetById(integer);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/budgetId/{integer}")
    @Override
    public ResponseEntity<Budget> getBudgetById(@PathVariable Integer integer) {
        Budget budget = budgetService.getBudgetById(integer);
        return new ResponseEntity<>(budget, HttpStatus.OK);
    }

    @GetMapping("/budgetNomDepartement/{budgetNomDepartement}")
    @Override
    public ResponseEntity<List<Budget>> getbudgetByNomDepartement(@PathVariable String budgetNomDepartement) {
        return new ResponseEntity<>( budgetService.getBudgetByNomDepartement(budgetNomDepartement),HttpStatus.OK);
    }

    @PutMapping("/budgetEdit/{integer}")
    @Override
    public ResponseEntity<Void> updateBudget(@Valid Budget budget) {
        budgetService.updateBudget(budget);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/listBudget")
    @Override
    public ResponseEntity<List<Budget>> getAllBudgets() {
        List<Budget> l =  budgetService.getAllBudget();
        return new ResponseEntity<>(l,HttpStatus.OK);
    }
}
