package org.codeberg.computerhuis.portaal;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

public class ModulithArchitectureTest {
    @Test
    void verifiesModularStructure() {
        ApplicationModules.of(Application.class).verify();
    }
}
