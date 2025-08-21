package nl.hakktastic.template.scs.config.testcontainers;

import eu.rekawek.toxiproxy.Proxy;
import eu.rekawek.toxiproxy.ToxiproxyClient;
import java.io.IOException;
import lombok.extern.slf4j.Slf4j;
import org.testcontainers.containers.Network;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.ToxiproxyContainer;
import org.testcontainers.utility.DockerImageName;

@Slf4j
public class ToxiproxyTestContainer {

  static final String PROXY_NAME_POSTGRES = "proxyPostgres";
  static final int PORT_EXPOSED_BY_PROXY_POSTGRESQL = 9666;
  static final int PORT_EXPOSED_BY_POSTGRESQL = 5432;
  static final String NETWORK_ALIAS_POSTGRESQL = "postgresql";

  private static final DockerImageName TOXI_PROXY_IMAGE_NAME = DockerImageName
      .parse("shopify/toxiproxy:2.1.4")
      .asCompatibleSubstituteFor("shopify/toxiproxy");

  public static ToxiproxyContainer of(Network network) {
    return new ToxiproxyContainer(TOXI_PROXY_IMAGE_NAME)
        .withNetwork(network)
        .withExposedPorts(8474, PORT_EXPOSED_BY_PROXY_POSTGRESQL);
  }

  public static void deleteProxy(Proxy proxy) throws IOException {
    if (proxy != null && proxy.isEnabled()) {
      proxy.toxics().getAll().forEach(toxic -> {
        try {
          toxic.remove();
          log.info("removed proxy='{}' toxic='{}'", proxy.getName(), toxic);
        } catch (IOException e) {
          throw new RuntimeException(e);
        }
      });
    } else if (proxy != null && !proxy.isEnabled()) {
      log.info("Unable to delete proxy='{}' because proxy is disabled", proxy.getName());
    }

    log.info("Unable to delete proxy because provided proxy is null");
  }

  public static String createJdbcUJrlToToxiproxyClient(ToxiproxyContainer toxiproxyContainer,
      PostgreSQLContainer postgreSQLContainer) {
    return String.format("jdbc:postgresql://%s:%d/%s", toxiproxyContainer.getHost(),
        toxiproxyContainer.getMappedPort(PORT_EXPOSED_BY_PROXY_POSTGRESQL),
        postgreSQLContainer.getDatabaseName());
  }

  public static Proxy createProxyForPostgreslContainerWith(ToxiproxyClient toxiproxyClient)
      throws IOException {
    final var listen = String.format("0.0.0.0:%d", PORT_EXPOSED_BY_PROXY_POSTGRESQL);
    final var upstream = NETWORK_ALIAS_POSTGRESQL + ":" + PORT_EXPOSED_BY_POSTGRESQL;

    return toxiproxyClient.createProxy(PROXY_NAME_POSTGRES, listen, upstream);
  }
}