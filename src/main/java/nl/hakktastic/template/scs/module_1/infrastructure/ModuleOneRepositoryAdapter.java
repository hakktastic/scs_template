package nl.hakktastic.template.scs.module_1.infrastructure;

import nl.hakktastic.template.scs.module_1.ModuleOneRepository;
import nl.hakktastic.template.scs.shared.architecture.hexagonal.Adapter;
import org.springframework.context.annotation.Profile;

@Adapter
@Profile("module1")
class ModuleOneRepositoryAdapter implements ModuleOneRepository {

}