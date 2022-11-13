package sn.uasz.api.users.model;

import lombok.Data;

import javax.persistence.*;

@Data
public class Ligne {

    public Integer id;
    public int prod ;
    public int quantite;
    public double total;
    public Status status = null;
    public String statusNom;
}
