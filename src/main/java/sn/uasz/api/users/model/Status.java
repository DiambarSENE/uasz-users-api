package sn.uasz.api.users.model;

import lombok.Data;

import javax.persistence.Column;


@Data
public class Status {
    public Long id;
    @Column(name = "nom",unique = true, nullable = false)
    public String nom;


}
