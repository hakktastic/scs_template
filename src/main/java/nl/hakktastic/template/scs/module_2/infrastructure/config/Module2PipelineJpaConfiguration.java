package nl.hakktastic.template.scs.module_2.infrastructure.config;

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
@Profile("module2")
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = Module2PipelineJpaConfiguration.PACKAGES_TO_SCAN,
    entityManagerFactoryRef = Module2PipelineJpaConfiguration.MODULE_2_PIPELINE_ENTITY_MANAGER_FACTORY,
    transactionManagerRef = Module2PipelineJpaConfiguration.MODULE_2_PIPELINE_TRANSACTION_MANAGER
)
class Module2PipelineJpaConfiguration {

  static final String PACKAGES_TO_SCAN = "nl.hakktastic.template.scs.module_2.infrastructure";
  static final String MODULE_2_PIPELINE_ENTITY_MANAGER_FACTORY = "module2PipelineEntityManagerFactory";
  static final String MODULE_2_PIPELINE_TRANSACTION_MANAGER = "module2PipelineTransactionManager";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_PIPELINE = "spring.datasource.module2.module2pipeline";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_PIPELINE_HIKARI = "spring.datasource.module2.module2pipeline.hikari";
  private static final String PERSISTENCE_UNIT = "module2pipeline";

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_PIPELINE)
  DataSourceProperties module2PipelineDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_PIPELINE_HIKARI)
  public DataSource module2PipelineDataSource() {
    return module2PipelineDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  EntityManagerFactoryBuilder module2PipelineEntityManagerFactoryBuilder(
      JpaProperties module2JpaProperties) {
    return new EntityManagerFactoryBuilder(
        new HibernateJpaVendorAdapter(),
        module2PipelineDataSource -> module2JpaProperties.getProperties(),
        null
    );
  }

  @Bean
  LocalContainerEntityManagerFactoryBean module2PipelineEntityManagerFactory(
      EntityManagerFactoryBuilder module2PipelineEntityManagerFactoryBuilder,
      DataSource module2PipelineDataSource) {
    return module2PipelineEntityManagerFactoryBuilder
        .dataSource(module2PipelineDataSource)
        .packages(
            PACKAGES_TO_SCAN)
        .persistenceUnit(PERSISTENCE_UNIT)
        .build();
  }

  @Bean
  PlatformTransactionManager module2PipelineTransactionManager(
      @Qualifier("module2PipelineEntityManagerFactory") EntityManagerFactory module2PipelineEntityManagerFactory) {
    return new JpaTransactionManager(module2PipelineEntityManagerFactory);
  }
}