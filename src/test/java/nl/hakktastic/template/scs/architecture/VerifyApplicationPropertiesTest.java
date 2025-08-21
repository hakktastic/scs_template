package nl.hakktastic.template.scs.architecture;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

class VerifyApplicationPropertiesTest {

  private static final String APPLICATION_VDI_YAML = "application-logback.yaml";
  private static final String LOGBACK_SPRING_XML = "logback-spring.xml";

  @Test
  void shouldNotContainApplicationVdiYaml() {
    final var resourceApplicationVdi =
        getClass().getClassLoader().getResource(APPLICATION_VDI_YAML);
    assertNull(resourceApplicationVdi,
        APPLICATION_VDI_YAML + " should not be present in src/main/resources");
  }

  @Test
  void shouldNotContainLogbackSpringXml() {
    final var resourceLogbackSpring =
        getClass().getClassLoader().getResource(LOGBACK_SPRING_XML);
    assertNull(resourceLogbackSpring,
        LOGBACK_SPRING_XML + " should not be present in src/main/resources");
  }
}