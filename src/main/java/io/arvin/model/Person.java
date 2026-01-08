package io.arvin.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Component
public class Person {
    private String name;

    @Autowired
    private Parrot parrot;

}
