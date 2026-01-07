package io.arvin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import io.arvin.model.Parrot;

@Configuration
@ComponentScan("io.arvin.model")
public class ProjectConfig {
}
