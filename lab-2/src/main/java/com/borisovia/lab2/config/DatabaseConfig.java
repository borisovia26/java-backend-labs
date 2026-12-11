package com.borisovia.lab2.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DatabaseConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseConfig.class);

    public static HikariDataSource createDataSource() {
        Properties properties = new Properties();

        try (InputStream input = DatabaseConfig.class.getResourceAsStream("/database.properties")) {

            if (input == null) {
                throw new IllegalStateException("Database properties file not found");
            }

            properties.load(input);

        } catch (IOException e) {
            LOGGER.error("Failed to load database properties", e);
            throw new IllegalStateException("Failed to load database properties", e);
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

        int maximumPoolSize;

        try {
            maximumPoolSize = Integer.parseInt(properties.getProperty("db.pool.max-size"));
        } catch (NumberFormatException e) {
            LOGGER.error("Invalid database pool size", e);
            throw new IllegalStateException("Invalid database pool size", e);
        }

        if (maximumPoolSize < 1) {
            throw new IllegalStateException("Database pool size must be positive");
        }

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(url);
        config.setUsername(username);
        config.setPassword(password);
        config.setMaximumPoolSize(maximumPoolSize);

        return new HikariDataSource(config);
    }
}
