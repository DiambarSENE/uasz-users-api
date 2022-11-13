package sn.uasz.api.users.model;


import lombok.Data;

import java.util.HashSet;
import java.util.Set;


@Data
public class AjouterPanier {

    int quantite;
    String sessionToken;
    int produitId;
    double prix;

}
