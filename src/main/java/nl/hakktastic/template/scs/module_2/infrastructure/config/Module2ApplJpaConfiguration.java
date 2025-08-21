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
    basePackages = Module2ApplJpaConfiguration.PACKAGES_TO_SCAN,
    entityManagerFactoryRef = Module2ApplJpaConfiguration.MODULE_2_APPL_ENTITY_MANAGER_FACTORY,
    transactionManagerRef = Module2ApplJpaConfiguration.MODULE_2_APPL_TRANSACTION_MANAGER
)
class Module2ApplJpaConfiguration {

  static final String PACKAGES_TO_SCAN = "nl.hakktastic.template.scs.module_2.infrastructure";
  static final String MODULE_2_APPL_ENTITY_MANAGER_FACTORY = "module2ApplEntityManagerFactory";
  static final String MODULE_2_APPL_TRANSACTION_MANAGER = "module2ApplTransactionManager";

  private static final String PERSISTENCE_UNIT = "module2appl";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_APPL = "spring.datasource.module2.module2appl";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_APPL_HIKARI = "spring.datasource.module2.module2appl.hikari";
  private static final String CONFIGURATION_PROPERTIES_JPA_HIBERNATE_MODULE_2 = "spring.jpa.hibernate.module2";

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_APPL)
  DataSourceProperties module2ApplDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_JPA_HIBERNATE_MODULE_2)
  JpaProperties module2JpaProperties() {
    return new JpaProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_2_MODULE_2_APPL_HIKARI)
  DataSource module2ApplDataSource() {
    return module2ApplDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  EntityManagerFactoryBuilder module2ApplEntityManagerFactoryBuilder(
      JpaProperties module2JpaProperties) {
    return new EntityManagerFactoryBuilder(
        new HibernateJpaVendorAdapter(),
        module2ApplDataSource -> module2JpaProperties.getProperties(),
        null
    );
  }

  @Bean
  LocalContainerEntityManagerFactoryBean module2ApplEntityManagerFactory(
      EntityManagerFactoryBuilder module2ApplEntityManagerFactoryBuilder,
      DataSource module2ApplDataSource) {

    return module2ApplEntityManagerFactoryBuilder
        .dataSource(module2ApplDataSource)
        .packages(
            PACKAGES_TO_SCAN)
        .persistenceUnit(PERSISTENCE_UNIT)
        .build();
  }

  @Bean
  PlatformTransactionManager module2ApplTransactionManager(
      @Qualifier("module2ApplEntityManagerFactory") EntityManagerFactory module2ApplEntityManagerFactory) {
    return new JpaTransactionManager(module2ApplEntityManagerFactory);
  }
}