package io.arvin.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PersonAutomwiredCtorDI {

     private Person person;
     private Parrot parrot;

     @Autowired
     public PersonAutomwiredCtorDI(Person person, Parrot parrot)
     {
        this.person = person;
        this.parrot = parrot;
     }
}
