package com.borisovia.lab2.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {

    public static HikariDataSource createDataSource() {
        Properties properties = new Properties();

        try (InputStream input = DatabaseConfig.class
                .getResourceAsStream("/database.properties")) {

            if (input == null) {
                throw new IllegalStateException(
                        "Database properties file not found");
            }

            properties.load(input);

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Failed to load database properties", e);
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || url.isBlank()) {
            throw new IllegalStateException("Database URL is not set");
        }

        if (username == null || username.isBlank()) {
            throw new IllegalStateException("Database username is not set");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD is not set");
        }

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(5);

        return new HikariDataSource(config);
    }
}
