package sn.uasz.api.users.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Collection;

@Entity
@Table(name = "Departements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartementDto implements Serializable {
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

}
