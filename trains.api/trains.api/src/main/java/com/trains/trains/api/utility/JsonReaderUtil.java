package com.trains.trains.api.utility;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
@Component
public class JsonReaderUtil {

    private  final ObjectMapper mapper = new ObjectMapper();

    public  Map<String, Map<String, Object>> readJson (String file ) throws IOException {

        InputStream is = getClass().getClassLoader().getResourceAsStream("data/" + file);

        TypeReference<Map<String, Map<String, Object>>> typeRef = new TypeReference<Map<String, Map<String, Object>>>() {
        };

        return mapper.readValue(is, typeRef);

    }
}
