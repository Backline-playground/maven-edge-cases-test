package com.backline.test.snapshot;

import com.fasterxml.jackson.databind.ObjectMapper;

public class SnapshotApp {
    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writeValueAsString(java.util.Map.of("module", "snapshot")));
    }
}
