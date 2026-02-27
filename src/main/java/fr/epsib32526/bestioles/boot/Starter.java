package fr.epsib32526.bestioles.boot;

import fr.epsib32526.bestioles.model.Animal;
import fr.epsib32526.bestioles.model.Person;
import fr.epsib32526.bestioles.model.Species;
import fr.epsib32526.bestioles.repository.AnimalRepository;
import fr.epsib32526.bestioles.repository.PersonRepository;
import fr.epsib32526.bestioles.repository.SpecieRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;



@Component
public class Starter implements CommandLineRunner {

    private final AnimalRepository animalRepository;
    private final SpecieRepository specieRepository;
    private final PersonRepository personRepository;

    @Autowired
    public Starter(AnimalRepository animalRepository, SpecieRepository specieRepository,  PersonRepository personRepository) {
        this.animalRepository = animalRepository;
        this.specieRepository = specieRepository;
        this.personRepository = personRepository;
    }
    @Override
    @Transactional
    public void run(String... args) throws Exception {



        /*
        // TESTS TP3

        System.out.println("=== Test findAll ===");
        List<Animal> allAnimals = animalRepository.findAll();
        if (allAnimals.isEmpty()) {
            System.out.println("Aucun animal dans la base.");
        } else {
            allAnimals.forEach(a -> System.out.println(" - " + a.getName()));
        }

        System.out.println("=== Test save ===");
        // Récupérer une espèce existante (ou créer si nécessaire)
        Species species = specieRepository.findById(1).orElse(null);
        if (species == null) {
            System.out.println("Espèce introuvable !");
            return;
        }

        Animal a1 = new Animal();
        a1.setName("Fluffy");
        a1.setColor("Blanc");
        a1.setSex("F");
        a1.setSpecies(species);

        Animal a2 = new Animal();
        a2.setName("Zia");
        a2.setColor("Noir");
        a2.setSex("M");
        a2.setSpecies(species);

        animalRepository.save(a1);
        animalRepository.save(a2);

        System.out.println("Après save:");
        animalRepository.findAll().forEach(System.out::println);

        System.out.println("=== Test findById ===");
        Animal animalTrouve = animalRepository.findById(2).get();
        System.out.println("Animal trouvé: " + animalTrouve.getName());

        System.out.println("=== Test delete ===");
        animalRepository.delete(a2);
        System.out.println("Animal supprimé : " + a2.getName());


        System.out.println("Après delete, nombre d'animaux: " + animalRepository.findAll().size());
        animalRepository.findAll().forEach(System.out::println);

       */

        /*

        // TESTS TP4
        System.out.println("=== TEST SpeciesRepository ===");
        Species s1 = specieRepository.findFirstByCommonName("Chien");
        System.out.println("Première espèce avec nom commun 'Chien': " + s1.getCommonName());

        List<Species> latinSearch = specieRepository.findByLatinNameContainingIgnoreCase("canis");
        System.out.println("Espèces contenant 'canis' dans le nom latin:");
        latinSearch.forEach(species -> System.out.println(" - " + species.getLatinName()));

        System.out.println("\n=== TEST PersonRepository ===");
        List<Person> personsByName = personRepository.findByLastnameOrFirstname("Dupont", "Alice");
        System.out.println("Personnes avec nom 'Dupont' ou prénom 'Alice':");
        personsByName.forEach(person -> System.out.println(" - " + person.getFirstname() + " " + person.getLastname()));

        List<Person> personsByAge = personRepository.findByAgeGreaterThanEqual(30);
        System.out.println("Personnes âgées de 30 ans ou plus:");
        personsByAge.forEach(person -> System.out.println(" - " + person.getFirstname() + " " + person.getAge()));

        System.out.println("\n=== TEST AnimalRepository ===");
        Animal a1 = animalRepository.findById(1).get();
        System.out.println("Animal avec ID 1: " + a1.getName());

        List<Animal> dogs = animalRepository.findBySpecies(s1);
        System.out.println("Animaux de l'espèce 'Chien':");
        dogs.forEach(animal -> System.out.println(" - " + animal.getName()));

        */


        /*
        // TESTS TP5

        System.out.println("=== Species : toutes ordonnées par nom commun ===");
        specieRepository.findAllOrderByCommonNameAsc().forEach(s ->
                System.out.println("Species: " + s.getCommonName() + " (" + s.getLatinName() + ")"));

        System.out.println("\n=== Species : nom commun LIKE 'can' ===");
        specieRepository.findByCommonNameLike("can").forEach(s ->
                System.out.println("Species trouvée: " + s.getCommonName()));

        System.out.println("\n=== Personnes : âge entre 5 et 50 ===");
        personRepository.findByAgeBetween(5, 50).forEach(p ->
                System.out.println("Personne: " + p.getFirstname() + " " + p.getLastname() + ", age: " + p.getAge()));

        System.out.println("\n=== Animal pour test des personnes ===");
        Animal testAnimal = animalRepository.findById(1).get();
        System.out.println("Animal utilisé: " + testAnimal.getName());

        System.out.println("\n=== Personnes possédant cet animal (JOIN) ===");
        personRepository.findPersonsWithAnimal(testAnimal).forEach(p ->
                System.out.println("Personne: " + p.getFirstname() + " " + p.getLastname()));

        System.out.println("\n=== Personnes possédant cet animal (MEMBER OF) ===");
        personRepository.findPersonsWithAnimalMemberOf(testAnimal).forEach(p ->
                System.out.println("Personne: " + p.getFirstname() + " " + p.getLastname()));

        System.out.println("\n=== Animal : compter le nombre d'animaux de sexe 'M' ===");
        long countMale = animalRepository.countBySex("M");
        System.out.println("Nombre d'animaux mâles: " + countMale);

        System.out.println("\n=== Animal : vérifier si un animal appartient à au moins une personne ===");
        boolean belongsToSomeone = animalRepository.existsAnimalAssignedToPerson(testAnimal);
        System.out.println("L'animal " + testAnimal.getName() + " appartient à une personne ? " + belongsToSomeone);


    }
    */


        // TESTS TP6

        System.out.println("\n=== Personnes sans animaux avant suppression ===");

        personRepository.findAll().forEach(p -> {
            if (p.getAnimals() == null || p.getAnimals().isEmpty()) {
                System.out.println("Personne sans animal: " + p.getFirstname() + " " + p.getLastname());
            }
        });

        personRepository.deletePersonWithoutAnimals();

        System.out.println("\n=== Personnes sans animaux après suppression ===");

        personRepository.findAll().forEach(p -> {
            if (p.getAnimals() == null || p.getAnimals().isEmpty()) {
                System.out.println("Personne sans animal: " + p.getFirstname() + " " + p.getLastname());
            }
        });

        System.out.println("\n=== Génération de 5 personnes ===");

        personRepository.generatePersons(5);
    }


}
