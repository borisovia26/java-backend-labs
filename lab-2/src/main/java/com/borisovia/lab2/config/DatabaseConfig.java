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

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(properties.getProperty("db.url"));
        config.setUsername(properties.getProperty("db.username"));
        config.setPassword(System.getenv("DB_PASSWORD"));
        config.setMaximumPoolSize(5);

        return new HikariDataSource(config);
    }
}
