package io.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var parrot = context.getBean(io.arvin.model.Parrot.class);
            parrot.setName("Polly");
            System.out.println("Parrot name: " + parrot.getName());
            
        }
    }
}