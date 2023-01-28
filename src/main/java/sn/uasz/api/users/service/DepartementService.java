package sn.uasz.api.users.service;

import sn.uasz.spi.users.model.Departement;


import java.util.List;

public interface DepartementService {
    void createDepartement(Departement departement);
    void deleteDepartement(Integer integer);
    List<Departement> getAllDepartement();
    void updateDepartement(Departement departement);

    Departement getDepartementById(Integer departementId);


}
