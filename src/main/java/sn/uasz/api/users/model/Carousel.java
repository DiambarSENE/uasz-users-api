package sn.uasz.api.users.model;


import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Lob;

@Data
public class Carousel {

    public Integer id;
    @Lob
    @Column(columnDefinition = "MEDIUMBLOB")
    public String image;
    public Long produitId;
}
