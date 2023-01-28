package sn.uasz.api.users.model;


import lombok.Data;

import javax.persistence.Column;
import java.math.BigDecimal;
import java.util.List;



@Data
public class Product {

    public Long id;
    @Column(name = "nom",unique = true, nullable = false)
    public String nom;
    public Long reference;
    public String libele;
    public String description;
    public Categorie categorie ;
    public String codeBarre;
    public BigDecimal prixDeRevient;
    public Double prixUnitaire;
    public String uniteDetail;
    public String uniteStock;
    public Double nbreArticleUniteStock;
    public Double prixUniteStock;
    public String images ;
    public String dateCreation;
    public Boolean archive;

    public String categories;

    public List<Carousel> carousel ;
}
