package com.example.config;

import java.util.Locale;
import java.util.Properties;
import java.io.InputStream;

import java.io.IOException;
import java.util.Set;

public class Config {

    private static final Properties properties = new Properties();

    private static final Set<String> SUPPORTED_ENVS = Set.of("dev", "qa");

    static {
        String env = System.getProperty("env");

        if (env == null || env.isBlank()) {
            throw new IllegalArgumentException(
                    "Environment is required. Use -Denv=dev or -Denv=qa");
        } else if (!SUPPORTED_ENVS.contains(env.trim().toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException(
                    "Unsupported environment: " + env
                            + ". Supported environments: " + SUPPORTED_ENVS);
        }

        String fileName = "config-" + env.trim().toLowerCase(Locale.ROOT) + ".properties";
        try (InputStream input = Config.class.getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new IllegalStateException(
                        "Configuration file not found: " + fileName);
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load configuration file: " + fileName,
                    e);
        }

    }

    public static String get(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing property value for " + key);
        }

        return value;
    }

}
