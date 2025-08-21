package nl.hakktastic.template.scs.module_1.infrastructure.config;

import javax.sql.DataSource;
import liquibase.integration.spring.SpringLiquibase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("module1")
class Module1LiquibaseConfiguration {

  @Bean
  SpringLiquibase module1Liquibase(Module1LiquibaseProperties module1LiquibaseProperties,
      DataSource module1PipelineDataSource) {

    SpringLiquibase liquibase = new SpringLiquibase();
    liquibase.setDataSource(module1PipelineDataSource);
    liquibase.setDefaultSchema(module1LiquibaseProperties.getDefaultSchema());
    liquibase.setChangeLog(module1LiquibaseProperties.getChangeLog());
    liquibase.setContexts(module1LiquibaseProperties.getContexts());
    liquibase.setDropFirst(module1LiquibaseProperties.isDropFirst());

    return liquibase;
  }

}