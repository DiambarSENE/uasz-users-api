package sn.uasz.api.users.model;


import java.io.Serializable;
import java.util.*;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;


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
    @Size(min = 2, max = 30, message = "Please provide your name")
    public String nom;

    @Column(name = "prenom", nullable=false)
    @Size(min = 2, max = 30,  message = "lease provide your last name")
    public String prenom;

    @Column(name = "email", unique=true, nullable=false)
    @Email(message = "Please provide a valid Email")
    @NotEmpty(message = "Please provide an email")
    public String email;

    @Column(name = "matricule",unique=true, nullable=false)
    @NotEmpty(message = "Please provide matricule")
    public String matricule;
    @Column(name = "telephone",unique=true, nullable=false)
    //@NotEmpty(message = "Please provide telephone")
    public Integer telephone;

    //@Column(name = "telephone")
    //public String dateCreation;
    @Column(name = "password", nullable=false)
   // @Size(min = 5, max = 15 ,message = "Your password must have at least 5 characters")
    @NotEmpty(message = "*Please provide your password")
    public String password;

    //@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="ufr_id")
    public UfrDto ufr = null;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="departement_id")
    public DepartementDto departement = null;

    //@Column(name = "roles")
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
    public List<RoleDto> roles = new ArrayList<>();


}
