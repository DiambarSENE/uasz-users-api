package sn.uasz.api.users.service;

import sn.uasz.spi.users.model.Ufr;

import java.util.List;

public interface UfrService {

    void createUfr(Ufr ufr);
    void deleteUfr(Integer integer);
    List<Ufr> getAllUfr();
    void updateUfr(Ufr ufr);
    Ufr getUfrById(Integer ufrId);
}
