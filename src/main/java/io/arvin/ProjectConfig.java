package io.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import io.arvin.model.Parrot;
import io.arvin.model.Person;
import lombok.experimental.var;

@Configuration
@ComponentScan("io.arvin.model")
public class ProjectConfig {

}
