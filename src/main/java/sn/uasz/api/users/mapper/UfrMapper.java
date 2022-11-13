package sn.uasz.api.users.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.users.model.UfrDto;
import sn.uasz.spi.users.model.Ufr;

import java.util.List;
import java.util.Optional;

@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated")
public interface UfrMapper {
    //@Mapping(target = "dateCreation", source = "dateCreation")

    UfrDto mapToUfrDto(Ufr ufr);
    Ufr mapToUfr(UfrDto ufrDto);
    List<Ufr> mapToUfrList(List<UfrDto> all);
    List<UfrDto> mapToUfrListDto(List<Ufr> all);
}
