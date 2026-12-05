package com.github.computerhuis.huishub.setting.postal.repository;

import org.springframework.data.repository.PagingAndSortingRepository;

import com.github.computerhuis.huishub.cdm.model.Postal;

public interface PostalRepository extends PagingAndSortingRepository<Postal, String> {
    Postal findByCode(String code);
}
