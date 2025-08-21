package nl.hakktastic.template.scs.architecture;

import static org.assertj.core.api.Assertions.assertThat;

import lombok.extern.slf4j.Slf4j;
import nl.hakktastic.template.scs.ScsTemplateApplication;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@Slf4j
class VerifyModulesTest {

  private ApplicationModules modules;

  @BeforeEach
  void beforeEach() {
    modules = ApplicationModules.of(ScsTemplateApplication.class);
  }

  @Test
  void verifyModules() {
    modules.forEach(applicationModule -> log.info("Module: '{}', package: '{}'",
        applicationModule.getIdentifier(),
        applicationModule.getBasePackage()));
    modules.verify();
  }

  @Test
  @Disabled("run only if you want to generate documentation")
  void writeDocumentation() {
    final var documenter = new Documenter(modules).writeDocumentation()
        .writeModuleCanvases()
        .writeIndividualModulesAsPlantUml()
        .writeModulesAsPlantUml();

    assertThat(documenter).isNotNull();
  }
}