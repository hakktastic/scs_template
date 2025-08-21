package nl.hakktastic.template.scs.module_1.infrastructure.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity(name = "module_one_entity")
public class ModuleOneJpaEntity {

  @Id
  @GeneratedValue
  private Long id;

  private String testColumn;
}