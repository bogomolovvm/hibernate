package org.example.hibernate.controller;

import org.example.hibernate.models.Person;
import org.example.hibernate.repository.PersonRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class RootController {

    private final PersonRepository personRepository;

    public RootController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @GetMapping("/persons/by-city")
    public List<Person> getPersonByCity(@RequestParam String city) {
        return personRepository.findByCityOfLiving(city);
    }

    @GetMapping("/persons/by-age")
    public List<Person> gerPersonByAgeGT(@RequestParam Integer age) {
        return personRepository.findByPkAgeLessThanOrderByPkAgeAsc(age);
    }
    @GetMapping("/persons/by-name-surname")
    public Optional<Person> getPersonByNameSurname(@RequestParam String name, @RequestParam String surname) {
        return personRepository.findByPkNameAndPkSurname(name, surname);

    }
}
