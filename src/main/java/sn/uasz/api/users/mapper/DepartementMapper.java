package sn.uasz.api.users.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.users.model.DepartementDto;
import sn.uasz.api.users.utils.DateMapper;
import sn.uasz.spi.users.model.Departement;

import java.util.List;

@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated", uses = DateMapper.class)
public interface DepartementMapper {

    DepartementDto mapToDepartementDto(Departement departement);
    Departement mapToDepartement(DepartementDto departementDto);
    List<Departement> mapToDepartementList(List<DepartementDto> all);

}
