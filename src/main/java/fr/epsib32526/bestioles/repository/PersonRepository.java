package fr.epsib32526.bestioles.repository;

import fr.epsib32526.bestioles.model.Animal;
import fr.epsib32526.bestioles.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepository extends JpaRepository<Person, Integer>, PersonRepositoryCustom {

    // Retourne les personnes ayant pour nom le premier paramètre ou pour prénom le second
    List<Person> findByLastnameOrFirstname(String lastname, String firstname);

    // Retourne toutes les personnes d'un âge supérieur ou égal au paramètre
    List<Person> findByAgeGreaterThanEqual(Integer age);


    // Personnes dont l'âge est entre ageMin et ageMax
    @Query("SELECT p FROM Person p WHERE p.age BETWEEN :min AND :max")
    List<Person> findByAgeBetween(@Param("min") int ageMin, @Param("max") int ageMax);

    // Personnes possédant l’animal fourni (inner join)
    @Query("SELECT p FROM Person p JOIN p.animals a WHERE a = :animal")
    List<Person> findPersonsWithAnimal(@Param("animal") Animal animal);

    // Option alternative avec MEMBER OF
    @Query("SELECT p FROM Person p WHERE :animal MEMBER OF p.animals")
    List<Person> findPersonsWithAnimalMemberOf(@Param("animal") Animal animal);
}
