package nl.hakktastic.template.scs.module_1;


import static nl.hakktastic.template.scs.config.testcontainers.PostgresqlTestContainer.createSqlConnection;
import static nl.hakktastic.template.scs.config.testcontainers.ToxiproxyTestContainer.createJdbcUJrlToToxiproxyClient;
import static nl.hakktastic.template.scs.config.testcontainers.ToxiproxyTestContainer.createProxyForPostgreslContainerWith;
import static nl.hakktastic.template.scs.config.testcontainers.ToxiproxyTestContainer.deleteProxy;

import eu.rekawek.toxiproxy.Proxy;
import eu.rekawek.toxiproxy.ToxiproxyClient;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import lombok.extern.slf4j.Slf4j;
import nl.hakktastic.template.scs.config.testcontainers.PostgresqlTestContainer;
import nl.hakktastic.template.scs.config.testcontainers.TestContainerNetwork;
import nl.hakktastic.template.scs.config.testcontainers.ToxiproxyTestContainer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.Network;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.ToxiproxyContainer;


@Slf4j
@ActiveProfiles({"local", "module1", "module1-test"})
public class Module1TestContainerConfig {

  protected static Proxy postgresqlToxiProxy;
  private static Network network;
  private static ToxiproxyContainer toxiproxyContainer;
  private static PostgreSQLContainer postgreSQLContainer;
  private static Connection sqlConnection;

  @DynamicPropertySource
  static void configure(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.module1.module1appl.url",
        () -> createJdbcUJrlToToxiproxyClient(toxiproxyContainer, postgreSQLContainer));
  }

  @BeforeAll
  static void beforeAll() throws IOException, SQLException {
    createNetwork();
    createContainers();
    startContainers();
    createProxiesForToxiproxy();
    sqlConnection = createSqlConnection(postgreSQLContainer);
    initializeDatabaseSchema();
  }

  private static void createNetwork() {
    network = TestContainerNetwork.of();
  }

  private static void createContainers() {
    toxiproxyContainer = ToxiproxyTestContainer.of(network);
    postgreSQLContainer = PostgresqlTestContainer.of(network);
  }

  private static void startContainers() {
    toxiproxyContainer.start();
    postgreSQLContainer.start();
  }

  private static void createProxiesForToxiproxy() throws IOException {
    final var toxiproxyClient = new ToxiproxyClient(toxiproxyContainer.getHost(),
        toxiproxyContainer.getControlPort());
    postgresqlToxiProxy = createProxyForPostgreslContainerWith(toxiproxyClient);
  }

  private static void initializeDatabaseSchema() throws SQLException, IOException {
    //executeSqlInitScripts(sqlConnection);
  }

  private static void deleteProxiesForToxiProxy() throws IOException {
    deleteProxy(postgresqlToxiProxy);
  }

  @AfterEach
  void afterEach() throws IOException {
    truncatePostgresTables();
    deleteProxiesForToxiProxy();
  }

  private void truncatePostgresTables() {
    try {
      sqlConnection.createStatement().execute("TRUNCATE TABLE module_1.module_one_entity CASCADE");
    } catch (SQLException e) {
      log.warn("Error occurred while executing SQL statement: {}", e.getMessage());
    }
  }
}