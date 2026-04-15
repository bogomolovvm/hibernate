package org.example.hibernate.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.example.hibernate.models.Person;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional()
    public List<Person> getPersonsByCity(String city) {
        return em.createQuery(
                        "SELECT p FROM Person p WHERE p.cityOfLiving = :city ORDER BY p.cityOfLiving",
                        Person.class)
                .setParameter("city", city)
                .getResultList();
    }

}
