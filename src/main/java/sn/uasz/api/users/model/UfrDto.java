package sn.uasz.api.users.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "Ufrs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UfrDto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public Integer id;
    @Column(name = "nom",unique = true, nullable = false)
    public String nom;
    @Column(name = "dateCreation")
    public String dateCreation;


    @Column(name = "userId")
    public Integer userId;

    public UfrDto(String nom,String dateCreation){
        super();
        this.nom = nom;
        this.dateCreation = dateCreation;
    }

}
