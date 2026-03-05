package com.people.management.service;

import com.people.management.repository.PersonRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.stereotype.Service;

@Service
@Data
public class PersonService {

    private final PersonRepository personRepository;

    @Transactional
    public void testPersonPersistanceContext(Long id){
        var person1 = personRepository.findById(id).orElseThrow();
        var person2 = personRepository.findById(id).orElseThrow();

        System.out.println(person1);
        System.out.println(person2);
        System.out.println(person1 == person2);

        person1.setName("Random Name");
    }
}
