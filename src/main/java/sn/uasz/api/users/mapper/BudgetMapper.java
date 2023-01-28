package sn.uasz.api.users.mapper;


import org.mapstruct.Mapper;
import sn.uasz.api.users.model.BudgetDto;
import sn.uasz.api.users.model.RoleDto;
import sn.uasz.api.users.utils.DateMapper;
import sn.uasz.spi.users.model.Budget;
import sn.uasz.spi.users.model.Role;

import java.util.List;


@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated",uses = DateMapper.class)
public interface BudgetMapper {

    BudgetDto mapToBudgetDto(Budget budget);
    Budget mapToBudget(BudgetDto budgetDto);
    List<Budget> mapToBudgetList(List<BudgetDto> all);

}
