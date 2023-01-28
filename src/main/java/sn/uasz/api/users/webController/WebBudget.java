package sn.uasz.api.users.webController;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.api.users.service.BudgetService;
import sn.uasz.api.users.service.UserService;
import sn.uasz.spi.users.model.Budget;

import java.security.Principal;

@Slf4j
@Controller
public class WebBudget {


    @Autowired
    private BudgetService budgetService;
    @Autowired
    private UserService userService;


  //===================       budget                          ===========================================================
  @GetMapping("/chefDepartement/list-budget")
  public String listRole(Model model,Principal principal) {
      if (principal == null){
          return "/connecter";
      }
      String username = principal.getName();
      UserDto userEmail = userService.findByEmail(username);
      model.addAttribute("nomChefDepartement", userEmail.getPrenom());

      model.addAttribute("budgetList", budgetService.getBudgetByNomDepartement(userEmail.getDepartement().getNom()));
      return "/chefDepartement/list-budget";
  }
    @GetMapping("/chefDepartement/budgetById/{budgetId}")
    @ResponseBody
    public Budget BudgetId(@PathVariable Integer budgetId) {
        return budgetService.getBudgetById(budgetId);

    }

    @PostMapping("/createBudget")
    public String CreateBudget(@ModelAttribute Budget budget, Principal principal, Model model, BindingResult result ) {
        if (principal == null){
            return "/connecter";
        }
        String username = principal.getName();
        UserDto user = userService.findByEmail(username);


        budget.setUserId(Math.toIntExact(user.getId()));
        budget.setNomDepartement(user.getDepartement().getNom());
        budgetService.createBudget(budget);
        model.addAttribute("success","budget ajouter avec success");
        return "redirect:/chefDepartement/list-budget";
    }
    @GetMapping("/chefDepartement/deleteBudget/{id}")
    public String deleteBudget(@PathVariable("id") Integer id) {
        budgetService.deleteBudgetById(id);
        return "redirect:/chefDepartement/list-budget";
    }

    @PostMapping("/update-budget")
    public String updateBudget(@ModelAttribute Budget budget) {
      budgetService.updateBudget(budget);
      return "redirect:/chefDepartement/list-budget";
    }



//===================   and     budget                    ===========================================================
}