package sn.uasz.api.users.model;


import lombok.Data;



@Data
public class AjouterPanier {

    public int quantite;
    public String sessionToken;
    public int produitId;
    public double prix;
    public int idUser;

}
