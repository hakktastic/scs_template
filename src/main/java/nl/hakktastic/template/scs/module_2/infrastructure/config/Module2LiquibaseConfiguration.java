package nl.hakktastic.template.scs.module_2.infrastructure.config;

import javax.sql.DataSource;
import liquibase.integration.spring.SpringLiquibase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("module2")
class Module2LiquibaseConfiguration {

  @Bean
  SpringLiquibase module2Liquibase(Module2LiquibaseProperties module2LiquibaseProperties,
      DataSource module2PipelineDataSource) {

    SpringLiquibase liquibase = new SpringLiquibase();
    liquibase.setDataSource(module2PipelineDataSource);
    liquibase.setDefaultSchema(module2LiquibaseProperties.getDefaultSchema());
    liquibase.setChangeLog(module2LiquibaseProperties.getChangeLog());
    liquibase.setContexts(module2LiquibaseProperties.getContexts());
    liquibase.setDropFirst(module2LiquibaseProperties.isDropFirst());

    return liquibase;
  }
}