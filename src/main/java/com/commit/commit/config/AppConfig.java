package com.commit.commit.config;

import java.io.InputStream;
import java.util.Properties;

public final class AppConfig {

    private static final Properties props = new Properties();

    static {
        try (InputStream in = AppConfig.class.getResourceAsStream("/config.properties")) {
            if (in == null) throw new RuntimeException("Missing config.properties");
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static String apiBaseUrl() {
        return props.getProperty("api.baseUrl");
    }
}
