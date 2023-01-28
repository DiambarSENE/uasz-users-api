package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.mapper.DepartementMapper;
import sn.uasz.api.users.model.DepartementDto;
import sn.uasz.api.users.repository.DepartementRepository;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.spi.users.model.Departement;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class DepartementServiceImpl implements DepartementService {
    @Autowired
    private DepartementRepository departementRepository;
    @Autowired
    private DepartementMapper departementMapper;
    @Override
    public void createDepartement(Departement departement) {
        DepartementDto departementDto = departementMapper.mapToDepartementDto(departement);

        departementDto.setDateCreation(asString(new Date()));
        departementRepository.save(departementDto);
    }
    private String asString(Date date) {
        return date != null ? new SimpleDateFormat( "yyyy-MM-dd" )
                .format( date ) : null;
    }
    @Override
    public void deleteDepartement(Integer integer) {

        departementRepository.deleteById(integer);
    }

    @Override
    public List<Departement> getAllDepartement() {
        List<DepartementDto> listDepartement  = (List<DepartementDto>) departementRepository.findAll();
        //if(listDepartement.isEmpty())
           // throw new UserNotExistsException("Aucun departement n'est disponible");
        return departementMapper.mapToDepartementList(listDepartement);
    }

    @Override
    public void updateDepartement(Departement departement) {
        DepartementDto departementDto = departementMapper.mapToDepartementDto(departement);
        departementDto.setNom(departement.getNom());
        departementDto.setDateCreation(asString(new Date()));
        departementRepository.save(departementDto);
    }

    @Override
    public Departement getDepartementById(Integer departementId) {
        DepartementDto departementDto = departementRepository.findByid(departementId);
        //if(userDto.isEmpty())
        // throw new UserNotExistsException("Le User correspondant à l'id " + userId + " n'existe pas");
        return departementMapper.mapToDepartement(departementDto);
    }
}
