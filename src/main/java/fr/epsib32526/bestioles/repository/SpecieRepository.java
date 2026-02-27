package fr.epsib32526.bestioles.repository;

import fr.epsib32526.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecieRepository extends JpaRepository<Species, Integer> {

    // Retourne la première espèce dont le nom commun est exactement celui fourni
    Species findFirstByCommonName(String commonName);

    // Retourne une liste d'espèces dont le nom latin contient la chaîne fournie, insensible à la casse
    List<Species> findByLatinNameContainingIgnoreCase(String latinNamePart);

    // Toutes les espèces, ordonnées par nom commun ascendant
    @Query("SELECT s FROM Species s ORDER BY s.commonName ASC")
    List<Species> findAllOrderByCommonNameAsc();

    // Espèces dont le nom commun correspond à un LIKE
    @Query("SELECT s FROM Species s WHERE s.commonName LIKE %:name%")
    List<Species> findByCommonNameLike(@Param("name") String name);

}
