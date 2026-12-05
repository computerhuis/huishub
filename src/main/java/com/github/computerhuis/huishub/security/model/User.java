package com.github.computerhuis.huishub.security.model;

import com.github.computerhuis.huishub.cdm.model.Person;

public record User(
    Long id,
    String firstName,
    String infix,
    String lastName) implements Person {
}
