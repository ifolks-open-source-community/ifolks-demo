package org.ifolks.demo.persistence;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan(basePackages = "org.ifolks.demo.model")
@EnableJpaRepositories(basePackages = "org.ifolks.demo.persistence.interfaces")
public class PersistenceConfig {

}
