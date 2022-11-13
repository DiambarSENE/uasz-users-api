package sn.uasz.api.users.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "Ufrs")
@Data
@NoArgsConstructor
public class UfrDto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    public Integer id;
    @Column(name = "nom")
    public String nom;
    @Column(name = "dateCreation")
    public String dateCreation;


    @Column(name = "userId")
    public Integer userId;
    //@OneToMany(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    //@JoinColumn(name="user_id")
    //public UserDto userId = null;

    public UfrDto(String nom,String dateCreation){
        super();
        this.nom = nom;
        this.dateCreation = dateCreation;
    }

}
