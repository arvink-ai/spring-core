package io.arvin;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var parrot = context.getBean("getParrot", io.arvin.model.Parrot.class);
            System.out.println("Parrot name: " + parrot.getName());
            var parrot2 = context.getBean("getParrot", io.arvin.model.Parrot.class); // referringg to bean by id, method name id by default
            System.out.println("should be true: " + (parrot == parrot2));
            var parrot3 = context.getBean("getParrot2", io.arvin.model.Parrot.class);
            System.out.println("should be false: " + (parrot == parrot3));
            var app = context.getBean(String.class);
            System.out.println("App name: " + app);   
        }
    }
}