package nl.hakktastic.template.scs;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles(value = {"local", "module1", "module2"})
class ScsTemplateApplicationTests {

  @Test
  void contextLoads() {
    // smoke test
  }
}