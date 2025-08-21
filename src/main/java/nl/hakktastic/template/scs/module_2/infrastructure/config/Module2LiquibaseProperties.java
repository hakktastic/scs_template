package nl.hakktastic.template.scs.module_2.infrastructure.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Getter
@Setter
@Configuration
@Profile("module2")
@ConfigurationProperties(prefix = "spring.liquibase.module2")
class Module2LiquibaseProperties {

  private String changeLog;
  private String defaultSchema;
  private String contexts;
  private boolean dropFirst;
}