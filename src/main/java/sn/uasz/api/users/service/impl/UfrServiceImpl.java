package sn.uasz.api.users.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.uasz.api.users.exception.UserNotExistsException;
import sn.uasz.api.users.mapper.UfrMapper;
import sn.uasz.api.users.model.UfrDto;
import sn.uasz.api.users.model.UserDto;
import sn.uasz.api.users.repository.UfrRepository;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.spi.users.model.Ufr;
import sn.uasz.spi.users.model.User;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UfrServiceImpl implements UfrService {
    @Autowired
    private UfrRepository ufrRepository;
    @Autowired
    private UfrMapper ufrMapper;
    @Override
    public void createUfr(Ufr ufr) {
        System.out.println("input ufr: " + ufr.toString());
        UfrDto ufrDto = ufrMapper.mapToUfrDto(ufr);
        ufrDto.setDateCreation(String.valueOf(new Date()));

        ufrRepository.save(ufrDto);

    }

    @Override
    public void deleteUfr(Integer integer) {
        ufrRepository.deleteById(integer);
    }
    @Override
    public List<Ufr> getAllUfr() {
        List<UfrDto> listUfr  = (List<UfrDto>) ufrRepository.findAll();
        if(listUfr.isEmpty())
            throw new UserNotExistsException("Aucun ufr n'est disponible");
        return ufrMapper.mapToUfrList(listUfr);
    }

    @Override
    public void updateUfr(Ufr ufr) {
        UfrDto ufrDto = ufrMapper.mapToUfrDto(ufr);
        ufrRepository.save(ufrDto);
    }
    @Override
    public Ufr getUfrById(Integer ufrId) throws UserNotExistsException{
        UfrDto ufrDto = ufrRepository.findByid(ufrId);
        //if(userDto.isEmpty())
        // throw new UserNotExistsException("Le User correspondant à l'id " + userId + " n'existe pas");
        return ufrMapper.mapToUfr(ufrDto);

    }

}
