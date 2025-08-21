package nl.hakktastic.template.scs.shared.infrastructure.config;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.autoconfigure.orm.jpa.JpaProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = {AuditorJpaConfiguration.PACKAGES_TO_SCAN},
    entityManagerFactoryRef = AuditorJpaConfiguration.SHARED_AUDITOR_ENTITY_MANAGER_FACTORY,
    transactionManagerRef = AuditorJpaConfiguration.SHARED_AUDITOR_TRANSACTION_MANAGER
)
class AuditorJpaConfiguration {

  static final String PACKAGES_TO_SCAN = "nl.hakktastic.template.scs";
  static final String SHARED_AUDITOR_ENTITY_MANAGER_FACTORY = "sharedAuditorEntityManagerFactory";
  static final String SHARED_AUDITOR_TRANSACTION_MANAGER = "sharedAuditorTransactionManager";

  private static final String PERSISTENCE_UNIT = "auditor";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_SHARED_AUDITOR = "spring.datasource.shared.auditor";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_SHARED_AUDITOR_HIKARI = "spring.datasource.shared.auditor.hikari";
  private static final String CONFIGURATION_PROPERTIES_JPA_HIBERNATE_AUDITOR = "spring.jpa.hibernate.shared";

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_SHARED_AUDITOR)
  DataSourceProperties sharedAuditorDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_JPA_HIBERNATE_AUDITOR)
  JpaProperties auditorJpaProperties() {
    return new JpaProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_SHARED_AUDITOR_HIKARI)
  DataSource sharedAuditorDataSource() {
    return sharedAuditorDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  EntityManagerFactoryBuilder sharedAuditorEntityManagerFactoryBuilder(
      JpaProperties auditorJpaProperties) {
    return new EntityManagerFactoryBuilder(
        new HibernateJpaVendorAdapter(),
        sharedAuditorDataSource -> auditorJpaProperties.getProperties(),
        null
    );
  }

  @Bean
  @Primary
  LocalContainerEntityManagerFactoryBean sharedAuditorEntityManagerFactory(
      EntityManagerFactoryBuilder sharedAuditorEntityManagerFactoryBuilder,
      DataSource sharedAuditorDataSource) {

    return sharedAuditorEntityManagerFactoryBuilder
        .dataSource(sharedAuditorDataSource)
        .packages(PACKAGES_TO_SCAN)
        .persistenceUnit(PERSISTENCE_UNIT)
        .build();
  }

  @Bean
  PlatformTransactionManager sharedAuditorTransactionManager(
      @Qualifier("sharedAuditorEntityManagerFactory") EntityManagerFactory sharedAuditorEntityManagerFactory) {
    return new JpaTransactionManager(sharedAuditorEntityManagerFactory);
  }
}