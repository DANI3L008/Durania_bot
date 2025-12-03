package com.duran.ia.util;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class JsonUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static Map<String,Object> toMap(String json) throws Exception {
        return MAPPER.readValue(json, Map.class);
    }
}
