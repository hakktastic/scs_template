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
    basePackages = Module1ApplJpaConfiguration.PACKAGES_TO_SCAN,
    entityManagerFactoryRef = Module1ApplJpaConfiguration.MODULE_1_APPL_ENTITY_MANAGER_FACTORY,
    transactionManagerRef = Module1ApplJpaConfiguration.MODULE_1_APPL_TRANSACTION_MANAGER
)
class Module1ApplJpaConfiguration {

  static final String PACKAGES_TO_SCAN = "nl.hakktastic.template.scs.module_1.infrastructure";
  static final String MODULE_1_APPL_ENTITY_MANAGER_FACTORY = "module1ApplEntityManagerFactory";
  static final String MODULE_1_APPL_TRANSACTION_MANAGER = "module1ApplTransactionManager";

  private static final String PERSISTENCE_UNIT = "module1appl";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_APPL = "spring.datasource.module1.module1appl";
  private static final String CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_APPL_HIKARI = "spring.datasource.module1.module1appl.hikari";
  private static final String CONFIGURATION_PROPERTIES_JPA_HIBERNATE_MODULE_1 = "spring.jpa.hibernate.module1";

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_APPL)
  DataSourceProperties module1ApplDataSourceProperties() {
    return new DataSourceProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_JPA_HIBERNATE_MODULE_1)
  JpaProperties module1JpaProperties() {
    return new JpaProperties();
  }

  @Bean
  @ConfigurationProperties(CONFIGURATION_PROPERTIES_DATASOURCE_MODULE_1_MODULE_1_APPL_HIKARI)
  DataSource module1ApplDataSource() {
    return module1ApplDataSourceProperties()
        .initializeDataSourceBuilder()
        .build();
  }

  @Bean
  EntityManagerFactoryBuilder module1ApplEntityManagerFactoryBuilder(
      JpaProperties module1JpaProperties) {
    return new EntityManagerFactoryBuilder(
        new HibernateJpaVendorAdapter(),
        module1ApplDataSource -> module1JpaProperties.getProperties(),
        null
    );
  }

  @Bean
  LocalContainerEntityManagerFactoryBean module1ApplEntityManagerFactory(
      EntityManagerFactoryBuilder module1ApplEntityManagerFactoryBuilder,
      DataSource module1ApplDataSource) {

    return module1ApplEntityManagerFactoryBuilder
        .dataSource(module1ApplDataSource)
        .packages(
            PACKAGES_TO_SCAN)
        .persistenceUnit(PERSISTENCE_UNIT)
        .build();
  }

  @Bean
  PlatformTransactionManager module1ApplTransactionManager(
      @Qualifier("module1ApplEntityManagerFactory") EntityManagerFactory module1ApplEntityManagerFactory) {
    return new JpaTransactionManager(module1ApplEntityManagerFactory);
  }

}