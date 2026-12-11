package com.borisovia.lab2;

import com.borisovia.lab2.config.DatabaseConfig;
import com.borisovia.lab2.entity.Teacher;
import com.borisovia.lab2.repository.JdbcTeacherRepository;
import com.borisovia.lab2.repository.TeacherRepository;
import com.zaxxer.hikari.HikariDataSource;
import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.FlywayException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        try (HikariDataSource dataSource = DatabaseConfig.createDataSource()) {

            migrateDatabase(dataSource);

            TeacherRepository repository = new JdbcTeacherRepository(dataSource);

            demonstrateRepository(repository);
        }
    }

    private static void migrateDatabase(DataSource dataSource) {
        try {
            Flyway.configure().dataSource(dataSource).load().migrate();
        } catch (FlywayException e) {
            throw new IllegalStateException("Failed to migrate database", e);
        }
    }

    private static void demonstrateRepository(TeacherRepository repository) {

        int firstId = repository.save(new Teacher(0, "Ivan", 5));

        int secondId = repository.save(new Teacher(0, "Anna", 10));

        LOGGER.info("Saved teacher IDs: {}, {}", firstId, secondId);

        LOGGER.info("Teacher by ID: {}", repository.findById(firstId));

        LOGGER.info("Teacher by name: {}", repository.findByName("Anna"));

        LOGGER.info("All teachers: {}", repository.findAll());

        boolean updated = repository.update(new Teacher(firstId, "Ivan", 7));

        LOGGER.info("Teacher updated: {}", updated);

        LOGGER.info("Teacher after update: {}", repository.findById(firstId));

        repository.deleteById(secondId);

        LOGGER.info("Teacher after deletion: {}", repository.findById(secondId));

        LOGGER.info("All remaining teachers: {}", repository.findAll());
    }
}
