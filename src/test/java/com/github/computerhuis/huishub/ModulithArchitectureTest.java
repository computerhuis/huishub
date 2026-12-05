package com.github.computerhuis.huishub;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;

import com.github.computerhuis.huishub.Application;

public class ModulithArchitectureTest {
    @Test
    void verifiesModularStructure() {
        ApplicationModules.of(Application.class).verify();
    }
}
