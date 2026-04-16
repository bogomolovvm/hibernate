package org.example.hibernate.repository;

import org.example.hibernate.models.Person;
import org.example.hibernate.models.PersonPK;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, PersonPK> {

    @Query(value = "SELECT * FROM persons AS p WHERE p.city_of_living  = :cityOfLiving", nativeQuery = true)
    List<Person> findByCityOfLiving(String cityOfLiving);

    @Query(value = "SELECT * FROM persons AS p WHERE p.age <= :age ORDER BY p.age ASC", nativeQuery = true)
    List<Person> findByPkAgeLessThanOrderByPkAgeAsc(Integer age);

    @Query(value = "SELECT * FROM persons AS p WHERE p.name = :name AND p.surname = :surname", nativeQuery = true)
    Optional<Person> findByPkNameAndPkSurname(String name, String surname);
}
