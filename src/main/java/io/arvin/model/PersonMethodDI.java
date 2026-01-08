package io.arvin.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.Getter;

@Component
@Getter
public class PersonMethodDI {

    private Person person;
    private Parrot parrot;

    @Autowired
    public void setPerson(Person person){
        this.person = person;
    }

    public void setParrot(Parrot parrot){
        this.parrot = parrot;
    }    
}
