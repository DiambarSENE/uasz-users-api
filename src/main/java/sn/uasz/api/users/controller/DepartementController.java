package sn.uasz.api.users.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.uasz.api.users.service.DepartementService;
import sn.uasz.spi.users.DepartementApi;
import sn.uasz.spi.users.DepartementsApi;
import sn.uasz.spi.users.model.Departement;

import javax.validation.Valid;
import java.util.List;

@Validated
@Slf4j
@RestController
public class DepartementController implements DepartementApi, DepartementsApi {
    @Autowired
    private DepartementService departementService;

    @PostMapping("/createDepartement")
    @Override
    public ResponseEntity<Void> createDepartement(@Valid Departement departement) {
        log.info("creation d'un nouveau utilisateur");

        departementService.createDepartement(departement);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @DeleteMapping("/deleteDepartement/{integer}")
    @Override
    public ResponseEntity<Void> deleteDepartement(Integer integer) {
        departementService.deleteDepartement(integer);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Void> updateDepartement(String s, @Valid Departement departement) {
        departement.setNom(s);
        departementService.updateDepartement(departement);
        return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/departement/getAllDepartement")
    @Override
    public ResponseEntity<List<Departement>> getAllDepartement() {
        List<Departement> l =  departementService.getAllDepartement();
        return new ResponseEntity<>(l, HttpStatus.OK);
    }
}
