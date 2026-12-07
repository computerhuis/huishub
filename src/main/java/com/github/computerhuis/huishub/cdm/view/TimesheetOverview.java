package com.github.computerhuis.huishub.cdm.view;

import java.time.LocalDateTime;

import com.github.computerhuis.huishub.cdm.model.Person;

public record TimesheetOverview(
        Long personId,
        Long activityId,
        LocalDateTime registered,
        LocalDateTime unregistered,
        String firstName,
        String infix,
        String lastName) implements Person {
}
