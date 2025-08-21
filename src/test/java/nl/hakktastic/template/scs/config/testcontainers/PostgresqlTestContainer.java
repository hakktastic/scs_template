package nl.hakktastic.template.scs.config.testcontainers;

import static nl.hakktastic.template.scs.config.testcontainers.TestContainerNetwork.NETWORK_ALIAS_POSTGRESQL;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import lombok.extern.slf4j.Slf4j;
import org.testcontainers.containers.Network;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@Slf4j
public class PostgresqlTestContainer {

  public static final int PORT_EXPOSED_BY_POSTGRESQL = 5432;
  private static final DockerImageName POSTGRES_IMAGE_NAME = DockerImageName
      .parse("postgres:16.4-alpine3.20")
      .asCompatibleSubstituteFor("postgres");

  @SuppressWarnings("resource")
  public static PostgreSQLContainer<?> of(Network network) {
    return new PostgreSQLContainer<>(POSTGRES_IMAGE_NAME)
        .withNetwork(network)
        .withNetworkAliases(NETWORK_ALIAS_POSTGRESQL)
        .withExposedPorts(PORT_EXPOSED_BY_POSTGRESQL)
        .withDatabaseName("scs_template")
        .withUsername("owner")
        .withPassword("password");
  }

  public static void executeSqlInitScripts(Connection sqlConnection)
      throws IOException, SQLException {
    final var statement = sqlConnection.createStatement();
    final var sqlScriptFiles = Files.list(Paths.get("src/test/resources/postgres"))
        .filter(file -> file.getFileName().toString().startsWith("init-") && file.toString()
            .endsWith(".sql"))
        .toList();

    log.info("Found {} SQL scrip files", sqlScriptFiles.size());

    sqlScriptFiles.forEach(sqlScriptFile -> {
          log.info("Executing SQL script file: {}", sqlScriptFile.getFileName());

          try {
            final var sql = Files.readString(sqlScriptFile);
            statement.execute(sql);
          } catch (IOException | SQLException e) {
            log.warn("Error occurred while executing SQL script: {}", e.getMessage());
          }
        }
    );
  }

  public static Connection createSqlConnection(PostgreSQLContainer postgreSQLContainer)
      throws SQLException {
    return DriverManager.getConnection(postgreSQLContainer.getJdbcUrl(),
        postgreSQLContainer.getUsername(),
        postgreSQLContainer.getPassword());
  }
}