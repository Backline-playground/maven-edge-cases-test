package com.backline.test.nofix;

import com.fasterxml.jackson.databind.ObjectMapper;

public class NoFixApp {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writeValueAsString(java.util.Map.of("module", "no-fix")));
    }
}
