package org.codeberg.computerhuis.portaal.cdm.repository.converter;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.WritingConverter;

import java.util.Map;

@WritingConverter
public class MapToJsonConverter implements Converter<Map<String, String>, String> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public String convert(Map<String, String> source) {
        try {
            return mapper.writeValueAsString(source);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
}
