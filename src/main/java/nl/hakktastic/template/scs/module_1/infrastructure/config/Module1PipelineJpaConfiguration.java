package nl.hakktastic.template.scs.module_1.infrastructure.config;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@Profile("module1")
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = Module1PipelineJpaConfiguration.PACKAGES_TO_SCAN,
    entityManagerFactoryRef = Module1PipelineJpaConfiguration.MODULE_1_PIPELINE_ENTITY_MANAGER_FACTORY,
    transactionManagerRef = Module1PipelineJpaConfiguration.MODULE_1_PIPELINE_TRANSACTION_MANAGER
)
class Module1PipelineJpaConfiguration {

  static final String PACKAGES_TO_SCAN = "nl.hakktastic.template.scs.module_1.infrastructure";
  static final String MODULE_1_PIPELINE_ENTITY_MANAGER_FACTORY = "module1PipelineEntityManagerFactory";
  static final String MODULE_1_PIPELINE_TRANSACTION_MANAGER = "module1PipelineTransactionManager";

  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_PIPELINE = "spring.datasource.module1.module1pipeline";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_PIPELINE_HIKARI = "spring.datasource.module1.module1pipeline.hikari";
  private static final String PERSISTENCE_UNIT = "module1pipeline";

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_PIPELINE)
  DataSourceProperties module1PipelineDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_PIPELINE_HIKARI)
  DataSource module1PipelineDataSource() {
    return module1PipelineDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  EntityManagerFactoryBuilder module1PipelineEntityManagerFactoryBuilder(
      JpaProperties module1JpaProperties) {
    return new EntityManagerFactoryBuilder(
        new HibernateJpaVendorAdapter(),
        module1PipelineDataSource -> module1JpaProperties.getProperties(),
        null
    );
  }


  @Bean
  LocalContainerEntityManagerFactoryBean module1PipelineEntityManagerFactory(
      EntityManagerFactoryBuilder module1PipelineEntityManagerFactoryBuilder,
      DataSource module1PipelineDataSource) {
    return module1PipelineEntityManagerFactoryBuilder
        .dataSource(module1PipelineDataSource)
        .packages(
            PACKAGES_TO_SCAN)
        .persistenceUnit(PERSISTENCE_UNIT)
        .build();
  }

  @Bean
  PlatformTransactionManager module1PipelineTransactionManager(
      @Qualifier("module1PipelineEntityManagerFactory") EntityManagerFactory module1PipelineEntityManagerFactory) {
    return new JpaTransactionManager(module1PipelineEntityManagerFactory);
  }
}