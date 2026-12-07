package com.github.computerhuis.huishub.cdm.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("persons")
public record PersonName(
        @Id Long id,
        String firstName,
        String infix,
        String lastName) implements Person {
}
