package io.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var parrot = context.getBean(io.arvin.model.Parrot.class);
            System.out.println("Parrot name: " + parrot.getName());
            var parrot2 = context.getBean(io.arvin.model.Parrot.class);
            System.out.println("Parrot2 name: " + (parrot == parrot2));
            var parrot3 = context.getBean(io.arvin.model.Parrot.class);
            System.out.println("Parrot3 name: " + (parrot == parrot3));            
        }
    }
}