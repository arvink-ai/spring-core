package io.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import io.arvin.model.Parrot;

@Configuration
public class ProjectConfig {

    @Bean
    public Parrot getParrot() {
        var p = new Parrot();
        p.setName("Polly");
        return p;
    }

    @Bean
    public Parrot getParrot2() {
        var p = new Parrot();
        p.setName(" Molly");
        return p;
    }
    @Bean
    public String getAppName(){
        return "My AOP Application";
    }
    @Bean
    public String randomId(){
        return "My AOP Application";
    }
    @Bean
    @Primary
    public String randomIdPrimary(){
        return "My AOP Application: via primary bean";
    }
}
