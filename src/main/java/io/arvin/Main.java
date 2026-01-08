package io.arvin;

import java.util.function.Supplier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import io.arvin.model.Parrot;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var p3 = context.getBean( io.arvin.model.Parrot.class);
            var person = context.getBean(io.arvin.model.Person.class);
            System.out.println("parrot and person " + (p3 == person.getParrot()));
            var p4 = context.getBean(io.arvin.model.PersonMethodDI.class);
            var p5 = context.getBean(io.arvin.model.PersonAutomwiredCtorDI.class);
            System.out.println("parrot and person " + (p3 == person.getParrot()));
            p4.getPerson();
            System.out.println("parrot and person " + (p3 == person.getParrot()));
        }
    }
}