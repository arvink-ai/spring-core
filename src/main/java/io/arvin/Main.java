package io.arvin;

import java.util.function.Supplier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import io.arvin.model.Parrot;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try(var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
            var parrot = new Parrot();
            Supplier<io.arvin.model.Parrot> supplier = () -> parrot;
            context.registerBean("parrot1", io.arvin.model.Parrot.class, supplier);
            var p1 = context.getBean("parrot1", io.arvin.model.Parrot.class);
            p1.setName("Polly");
            System.out.println("Parrot Name: " + p1.getName());
            var p2 = context.getBean(io.arvin.model.Parrot.class);
            System.out.println("Parrot Name: " + p2.getName());
            context.registerBean("parrot2", io.arvin.model.Parrot.class, () -> {
                var p = new Parrot();
                p.setName("Mango");
                return p;
            });
            var p3 = context.getBean("parrot2", io.arvin.model.Parrot.class);
            System.out.println("Parrot Name: " + p3.getName());
            System.out.println( "false -- Are p1 and p3 same? " + (p1 == p3) );
            var p4 = context.getBean("parrot2", io.arvin.model.Parrot.class);
            System.out.println("Parrot Name: " + p4.getName());
            System.out.println( "true -- Are p3 and p4 same? " + (p3 == p4) );
        }
    }
}