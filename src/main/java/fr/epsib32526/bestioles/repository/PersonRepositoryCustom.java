package fr.epsib32526.bestioles.repository;

public interface PersonRepositoryCustom {

    // Méthode pour supprimer les personnes sans animaux
    void deletePersonWithoutAnimals();

    // Methode pour générer des entités
    void generatePersons(int number);


}
