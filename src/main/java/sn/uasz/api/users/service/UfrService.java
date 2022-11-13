package sn.uasz.api.users.service;

import sn.uasz.api.users.model.RoleDto;
import sn.uasz.spi.users.model.Role;
import sn.uasz.spi.users.model.Ufr;

import javax.validation.Valid;
import java.util.List;

public interface UfrService {

    void createUfr(Ufr ufr);
    void deleteUfr(Integer integer);
    List<Ufr> getAllUfr();
    void updateUfr(Ufr ufr);
    Ufr getUfrById(Integer ufrId);
}
