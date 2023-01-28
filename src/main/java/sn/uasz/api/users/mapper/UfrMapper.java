package sn.uasz.api.users.mapper;

import org.mapstruct.Mapper;
import sn.uasz.api.users.model.UfrDto;
import sn.uasz.api.users.utils.DateMapper;
import sn.uasz.spi.users.model.Ufr;


import java.util.List;


@Mapper(componentModel = "spring", implementationPackage = "<PACKAGE_NAME>.generated",uses = DateMapper.class)
public interface UfrMapper {

    UfrDto mapToUfrDto(Ufr ufr);
    Ufr mapToUfr(UfrDto ufrDto);
    List<Ufr> mapToUfrList(List<UfrDto> all);

}
