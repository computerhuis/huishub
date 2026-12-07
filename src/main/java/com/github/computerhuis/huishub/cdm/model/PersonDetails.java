package com.github.computerhuis.huishub.cdm.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public record PersonDetails(
        Long id,
        String initials,
        @NotBlank
        String firstName,
        String infix,
        @NotBlank
        String lastName,
        LocalDate dateOfBirth,
        String email,
        String mobile,
        String telephone,
        String postalCode,
        String street,
        Integer houseNumber,
        String houseNumberAddition,
        String city,
        String comments,
        LocalDateTime registered,
        LocalDateTime unregistered,
        boolean volunteer,
        boolean admin) implements Person {

    public static PersonDetails empty() {
        return new PersonDetails(
                null, null, "", null, "", null, null, null, null, null, null, null,
                null, null, null, null, null, false, false);
    }
}
