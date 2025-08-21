package nl.hakktastic.template.scs.module_1.infrastructure.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Getter
@Setter
@Configuration
@Profile("module1")
@ConfigurationProperties(prefix = "spring.liquibase.module1")
class Module1LiquibaseProperties {

  private String changeLog;
  private String defaultSchema;
  private String contexts;
  private boolean dropFirst;
}