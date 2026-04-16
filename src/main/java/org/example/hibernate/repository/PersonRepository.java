package org.example.hibernate.repository;

import org.example.hibernate.models.Person;
import org.example.hibernate.models.PersonPK;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, PersonPK> {

    @Query("SELECT p FROM Person p WHERE p.cityOfLiving = :cityOfLiving")
    List<Person> findByCityOfLiving(String cityOfLiving);

    @Query("SELECT p FROM Person p WHERE p.pk.age <= :age ORDER BY p.pk.age ASC")
    List<Person> findByPkAgeLessThanOrderByPkAgeAsc(Integer age);

    @Query("SELECT p FROM Person p WHERE p.pk.name = :name AND p.pk.surname = :surname")
    Optional<Person> findByPkNameAndPkSurname(String name, String surname);
}
