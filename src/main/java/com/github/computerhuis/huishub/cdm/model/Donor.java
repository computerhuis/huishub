package com.github.computerhuis.huishub.cdm.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import jakarta.validation.constraints.NotBlank;

@Table("donors")
public record Donor(
        @Id Long id,
        @NotBlank String name,
        boolean reporting,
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
        LocalDateTime unregistered) {
}
