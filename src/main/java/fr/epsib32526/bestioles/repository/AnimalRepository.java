package fr.epsib32526.bestioles.repository;

import fr.epsib32526.bestioles.model.Animal;
import fr.epsib32526.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    List<Animal> findByName(String name);

    // Retourne tous les animaux d'une espèce donnée
    List<Animal> findBySpecies(Species species);

    // Retourne tous les animaux dont la couleur est dans la liste fournie
    List<Animal> findByColorIn(List<String> colors);

    @Query("SELECT a FROM Animal a WHERE a.sex = :sex")
    List<Animal> findAnimals(String sex);

    // Nombre d'animaux par sexe
    @Query("SELECT COUNT(a) FROM Animal a WHERE a.sex = :sex")
    long countBySex(@Param("sex") String sex);

    // Vérifier si un animal appartient à au moins une personne
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN TRUE ELSE FALSE END " +
            "FROM Person p JOIN p.animals a WHERE a = :animal")
    boolean existsAnimalAssignedToPerson(@Param("animal") Animal animal);
}
