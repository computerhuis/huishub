package org.codeberg.computerhuis.portaal.security.model;

import org.codeberg.computerhuis.portaal.cdm.model.Person;

public record User(
    Long id,
    String firstName,
    String infix,
    String lastName) implements Person {
}
