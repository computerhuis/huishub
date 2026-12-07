package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.repository.ListCrudRepository;

import com.github.computerhuis.huishub.cdm.model.PersonName;

public interface PersonRepository extends ListCrudRepository<PersonName, Long> {
}
