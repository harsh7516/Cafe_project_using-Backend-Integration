package com.surse.cornerCup.Entity.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.surse.cornerCup.Entity.PersonEntity;
import com.surse.cornerCup.Entity.repository.PersonRepository;


@RestController
public class PersonController {

    @Autowired
    private PersonRepository personRepository;

   
    
    
    
     @PostMapping("/contact")
    public String savePerson(

        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String address,
        @RequestParam String country,
        @RequestParam String city,
        @RequestParam String message
        
    )
    {
        PersonEntity person = new PersonEntity();

        person.setName(name);
        person.setEmail(email);
        person.setAddress(address);
        person.setCountry(country);
        person.setCity(city);
        person.setMessage(message);

        personRepository.save(person);

        return "Data added successfully";
    }
}
