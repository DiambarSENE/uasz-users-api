package sn.uasz.api.users.model;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class Panier {
    public Integer id;
    public int nbrProduit ;
    public Set<Ligne> lignes = new HashSet<>();
    public double total;
    public String sessionToken;
}
