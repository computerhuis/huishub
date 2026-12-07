package com.github.computerhuis.huishub.cdm.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.model.Donor;

public interface DonorRepository extends ListCrudRepository<Donor, Long>,
        PagingAndSortingRepository<Donor, Long> {
}
