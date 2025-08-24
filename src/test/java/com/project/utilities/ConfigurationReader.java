package com.project.utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigurationReader {

    private static final Properties properties = new Properties();

    static {
        try (FileInputStream input = new FileInputStream("configuration.properties")) {
            properties.load(input);
        } catch (Exception e) {
            // Log once; keep properties empty to avoid NPEs
            e.printStackTrace();
        }
    }

    public static String get(String keyName) {
        return properties.getProperty(keyName);
    }

    public static String getOrDefault(String keyName, String defaultValue) {
        String v = properties.getProperty(keyName);
        return (v == null || v.isBlank()) ? defaultValue : v;
    }
}
