package com.people.management;

import com.people.management.dto.BloodGroupStats;
import com.people.management.repository.PersonRepository;
import com.people.management.service.PersonService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PersonTest {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private PersonService personService;


    @Test
    public void testPerson(){
//        List<Person> personList = personRepository.findAll();
//        List<CPersonInfo> personList = personRepository.findAllPersonInfoConcrete();

//        personList.forEach(p -> System.out.println(p.toDisplay()));
//        for(CPersonInfo person : personList) {
//            System.out.println(person);
//        }

//        List<BloodGroupStats> bloodGroupStats = personRepository.countByBloodGroup();
//        bloodGroupStats.forEach(System.out::println);
//
//        int count = personRepository.updatePersonNameById("Jacque", 1L);
//        System.out.println("Number of records updated: " + count);

        personService.testPersonPersistanceContext(1L);

    }
}
