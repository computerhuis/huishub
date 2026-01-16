package org.codeberg.computerhuis.portaal.cdm.model;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public interface Person {

    String firstName();

    String infix();

    String lastName();

    default String fullname() {
        return Stream.of(firstName(), infix(), lastName())
            .filter(s -> s != null && !s.isBlank())
            .collect(Collectors.joining(" "));
    }
}
