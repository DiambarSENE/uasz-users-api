package sn.uasz.api.users.model;


import lombok.Data;

@Data
public class Commande {

    public Integer id;
    public String dateCreation;
    public String userEmail;
    public Panier panier = null;
    public Status status = null;
    public String statusNom;
    public String departement;
    public Integer ufrId;
    public String specifique;

}
