package org.codeberg.computerhuis.portaal.cdm.model;

import lombok.val;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("postal_codes")
public record Postal(
    @Id
    String code,
    Integer houseNumberMin,
    Integer houseNumberMax,
    String street,
    String url,
    String neighbourhood,
    String district,
    String city,
    String municipality,
    String province,
    Boolean pobox
) {
    public String getHouseNumbers() {
        val result = new StringBuilder();
        if (houseNumberMin != null) {
            result.append(houseNumberMin);
            result.append("-");
        }
        if (houseNumberMax != null) {
            result.append(houseNumberMax);
        }
        return result.toString().trim();
    }
}
