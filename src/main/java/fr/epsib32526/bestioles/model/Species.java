package fr.epsib32526.bestioles.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "species")
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",  nullable = false)
    private Integer id;

    private String commonName;
    private String latinName;

    @OneToMany(mappedBy = "species")
    private List<Animal> animals;

}
