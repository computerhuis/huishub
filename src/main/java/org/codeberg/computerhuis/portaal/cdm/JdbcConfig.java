package org.codeberg.computerhuis.portaal.cdm;

import org.codeberg.computerhuis.portaal.cdm.repository.converter.JsonToMapConverter;
import org.codeberg.computerhuis.portaal.cdm.repository.converter.MapToJsonConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.AbstractJdbcConfiguration;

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
