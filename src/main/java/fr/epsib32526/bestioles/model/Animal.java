package fr.epsib32526.bestioles.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "animal")
public class Animal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id",  nullable = false)
    private Integer id;

    @Column(name = "color",  length = 50)
    private String color;

    @Column(name = "name",  length = 50)
    private String name;

    @Column(name = "sex",  length = 255)
    private String sex;

    @ManyToOne
    @JoinColumn(name = "species_id", nullable = false)
    private Species species;

    @ManyToMany(mappedBy = "animals")
    private Set<Person> persons = new HashSet<>();



}