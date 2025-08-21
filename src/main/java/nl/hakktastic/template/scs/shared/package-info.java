@ApplicationModule(type = Type.OPEN)
@BoundedContext(name = "Shared Kernel", description = "Shared Features for this repository")
package nl.hakktastic.template.scs.shared;

import nl.hakktastic.template.scs.shared.architecture.ddd.BoundedContext;
import org.springframework.modulith.ApplicationModule;
import org.springframework.modulith.ApplicationModule.Type;