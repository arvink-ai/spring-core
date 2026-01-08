package io.arvin;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {"io.arvin.proxy", "io.arvin.service", "io.arvin.repository", "io.arvin.processor"})
public class ProjectConfig {

}
