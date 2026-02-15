package sn.uasz.api.users.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Entity
@Table(name = "Roles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "id")
    public Long id;
    @Column(name = "nom",unique = true, nullable = false)
    public String nom;
    @Column(name = "description")
    public String description;
    @Column(name = "dateCreation")
    public  String dateCreation;
    @Column(name = "userId")
    public Integer userId ;




}
