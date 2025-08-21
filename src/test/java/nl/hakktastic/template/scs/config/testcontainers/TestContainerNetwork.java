package nl.hakktastic.template.scs.config.testcontainers;

import org.testcontainers.containers.Network;

public class TestContainerNetwork {
  
  public static final String NETWORK_ALIAS_POSTGRESQL = "postgresql";

  public static Network of() {
    return Network.newNetwork();
  }
}