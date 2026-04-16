package org.example.hibernate.repository;

import org.example.hibernate.models.Person;
import org.example.hibernate.models.PersonPK;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, PersonPK> {

    List<Person> findByCityOfLiving(String cityOfLiving);
    List<Person> findByPkAgeLessThanOrderByPkAgeAsc(Integer age);
    Optional<Person> findByPkNameAndPkSurname(String name, String surname);
}
