package sn.uasz.api.users.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import sn.uasz.api.users.service.UfrService;
import sn.uasz.spi.users.UfrApi;
import sn.uasz.spi.users.UfrsApi;
import sn.uasz.spi.users.model.Ufr;

import javax.validation.Valid;
import java.util.List;

@Validated
@Slf4j
@RestController
public class UfrController implements UfrApi, UfrsApi {
    @Autowired
    private UfrService ufrService;

    @PostMapping("/ufr/createUfr")
    @Override
    public ResponseEntity<Void> createUfr(@Valid Ufr ufr) {
        ufrService.createUfr(ufr);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/ufr/delete/{integer}")
    @Override
    public ResponseEntity<Void> deleteUfr(@PathVariable Integer integer) {
        ufrService.deleteUfr(integer);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/ufr/listeRole")
    @Override
    public ResponseEntity<List<Ufr>> getAllUfr() {
        List<Ufr> listUfr =  ufrService.getAllUfr();
        return new ResponseEntity<>(listUfr,HttpStatus.OK);
    }

    @PutMapping("/ufrs/{nom}")
    @Override
    public ResponseEntity<Void> updateUfr(String s, @Valid Ufr ufr) {
        ufr.setNom(s);
        ufrService.updateUfr(ufr);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
