package com.example.api.github;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class GitHubConfig {

    private static final String BASE_URL;

    static {
        Properties props = new Properties();
        try (InputStream is = GitHubConfig.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (is != null) props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
        BASE_URL = props.getProperty("github_api_url", "https://api.github.com");
    }

    public static String getBaseUrl() {
        return BASE_URL;
    }
}