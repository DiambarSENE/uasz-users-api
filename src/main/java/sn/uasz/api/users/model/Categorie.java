package sn.uasz.api.users.model;


import lombok.Data;

import java.util.List;

@Data
public class Categorie {
    public Long id;

    public String nom;

    public String images;

    public Boolean archive;

    public String dateCreation;

    public List<Product> products ;

}
