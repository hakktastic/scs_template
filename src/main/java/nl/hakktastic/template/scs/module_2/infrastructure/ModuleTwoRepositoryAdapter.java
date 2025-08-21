package nl.hakktastic.template.scs.module_2.infrastructure;

import nl.hakktastic.template.scs.module_2.domain.ModuleTwoRepository;
import nl.hakktastic.template.scs.shared.architecture.hexagonal.Adapter;
import org.springframework.context.annotation.Profile;

@Adapter
@Profile("module2")
class ModuleTwoRepositoryAdapter implements ModuleTwoRepository {

}