package sn.uasz.api.users.model;


import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "Users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto implements Serializable {
    @Column(name = "id")
    @Id  @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nom", nullable=false)
    public String nom;

    @Column(name = "prenom", nullable=false)
    public String prenom;

    @Column(name = "email", unique=true, nullable=false)
    public String email;

    @Column(name = "matricule",unique=true, nullable=false)
    public String matricule;
    @Column(name = "telephone",unique=true, nullable=false)
    public Integer telephone;

    @Column(name = "password", nullable=false)
    public String password;
    @Column(name = "dateInscription", nullable=false)
    public String dateCreation;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="ufr_id")
    public UfrDto ufr = null;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="departement_id")
    public DepartementDto departement = null;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    public List<RoleDto> roles = new ArrayList<>();


}
