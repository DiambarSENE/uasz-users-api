package sn.uasz.api.users.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "Budget")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BudgetDto implements Serializable {
    @Column(name = "id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;
    @Column(name = "totalBudget")
    public double budgetMateriel;
    @Column(name = "totalBudgetSpecifique")
    public double budgetMaterielSpecifique;
    @Column(name = "nombreDePersonne")
    public int nombreDePersonne ;
    @Column(name = "sommePourChaquePersonne", nullable=false)
    public double sommePourChaquePersonne;

    @Column(name = "dateCreation")
    public String dateCreation;

    @Column(name = "userId")
    public Integer userId;
    @Column(name = "nomDepartement")
    public String nomDepartement;
    @Column(name = "active")
    public Boolean active;
}
