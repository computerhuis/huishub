package com.github.computerhuis.huishub.cdm;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration;

import com.github.computerhuis.huishub.cdm.repository.converter.JsonToMapConverter;
import com.github.computerhuis.huishub.cdm.repository.converter.MapToJsonConverter;

import java.util.List;

@Configuration
public class JdbcConfig extends AbstractJdbcConfiguration {

    @Override
    protected List<?> userConverters() {
        return List.of(
            new JsonToMapConverter(),
            new MapToJsonConverter()
        );
    }
}
