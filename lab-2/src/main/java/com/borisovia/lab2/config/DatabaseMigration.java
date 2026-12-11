package com.borisovia.lab2.config;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;

public class DatabaseMigration {

    private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseMigration.class);

    public static void migrate(DataSource dataSource) {
        try {
            Flyway.configure().dataSource(dataSource).load().migrate();

        } catch (FlywayException e) {
            LOGGER.error("Failed to migrate database", e);
            throw new IllegalStateException("Failed to migrate database", e);
        }
    }
}
