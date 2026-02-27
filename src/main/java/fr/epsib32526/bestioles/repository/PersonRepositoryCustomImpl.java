package fr.epsib32526.bestioles.repository;

import fr.epsib32526.bestioles.model.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Random;

@Repository
public class PersonRepositoryCustomImpl implements
        PersonRepositoryCustom{

    @PersistenceContext
    private EntityManager em;

    @Override
    public void deletePersonWithoutAnimals() {
        List<Person> persons = em
                .createQuery("SELECT p FROM Person p", Person.class)
                .getResultList();

        for (Person p : persons) {
            if (p.getAnimals() == null || p.getAnimals().isEmpty()) {
                em.remove(p);
            }
        }
    }


    @Override
    public void generatePersons(int number) {

        Random random = new Random();

        for(int i = 0; i < number; i++) {

            Person p = new Person();

            p.setAge(random.nextInt(60) + 18);
            p.setFirstname("First" + random.nextInt(1000));
            p.setLastname("Last" + random.nextInt(1000));
            p.setLogin("login" + random.nextInt(10000));
            p.setMdp("password");
            p.setActive(true);

            em.persist(p);
        }
    }
}



