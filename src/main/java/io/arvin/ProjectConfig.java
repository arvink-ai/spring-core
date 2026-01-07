package io.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.arvin.model.Parrot;

@Configuration
public class ProjectConfig {

    @Bean
    public Parrot getParrot() {
        var p = new Parrot();
        p.setName("Polly");
        return p;
    }
}
