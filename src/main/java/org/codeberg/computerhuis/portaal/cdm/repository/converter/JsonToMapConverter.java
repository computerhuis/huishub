package org.codeberg.computerhuis.portaal.cdm.repository.converter;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.convert.ReadingConverter;

import java.util.Map;

@ReadingConverter
public class JsonToMapConverter implements Converter<String, Map<String, String>> {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Map<String, String> convert(String source) {
        try {
            return mapper.readValue(source,
                new TypeReference<Map<String, String>>() {
                });
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }
}
