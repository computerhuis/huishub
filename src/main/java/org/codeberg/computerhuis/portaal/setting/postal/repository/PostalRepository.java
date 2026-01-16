package org.codeberg.computerhuis.portaal.setting.postal.repository;

import org.codeberg.computerhuis.portaal.cdm.model.Postal;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PostalRepository extends PagingAndSortingRepository<Postal, String> {
    Postal findByCode(String code);
}
