package com.demosite.framework.config;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class CapabilityLoader {
    public static JsonNode load(String fileName) {
        try (InputStream is = CapabilityLoader.class.getResourceAsStream("/DesiredCapabilities/" + fileName)) {
            if (is == null) throw new RuntimeException("Capabilities file not found: " + fileName);
            return new ObjectMapper().readTree(is);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load capability file: " + fileName, e);
        }
    }
}
