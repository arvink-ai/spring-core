package io.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import io.arvin.model.Parrot;
import io.arvin.model.Person;
import lombok.experimental.var;

@Configuration

public class ProjectConfig {


    @Bean
    public Parrot getParrot(){
        return new Parrot();
    }
    @Bean
    public Person getPerson(){
        var person =  new Person();
        person.setParrot(getParrot());
        return person;
    }    
}
