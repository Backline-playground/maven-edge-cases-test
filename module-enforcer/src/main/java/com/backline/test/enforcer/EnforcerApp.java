package com.backline.test.enforcer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

public class EnforcerApp {

    private final ObjectMapper jsonMapper = new ObjectMapper();
    private final ObjectMapper yamlMapper = new ObjectMapper(new YAMLFactory());

    public String toJson(Object obj) throws Exception {
        return jsonMapper.writeValueAsString(obj);
    }

    public String toYaml(Object obj) throws Exception {
        return yamlMapper.writeValueAsString(obj);
    }

    public static void main(String[] args) throws Exception {
        EnforcerApp app = new EnforcerApp();
        System.out.println(app.toJson(java.util.Map.of("format", "json")));
        System.out.println(app.toYaml(java.util.Map.of("format", "yaml")));
    }
}
