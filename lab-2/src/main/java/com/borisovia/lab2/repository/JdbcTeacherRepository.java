package com.borisovia.lab2.repository;

import com.borisovia.lab2.entity.Teacher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcTeacherRepository implements TeacherRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(JdbcTeacherRepository.class);

    private final DataSource dataSource;

    public JdbcTeacherRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public int save(Teacher teacher) {
        String sql = """
                INSERT INTO teacher (name, experience_years)
                VALUES (?, ?)
                RETURNING id
                """;

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, teacher.getName());
            statement.setInt(2, teacher.getExperienceYears());

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt("id");
                }

                throw new SQLException("Generated ID not found");
            }

        } catch (SQLException e) {
            LOGGER.error("Failed to save teacher", e);
            throw new RepositoryException("Failed to save teacher", e);
        }
    }

    @Override
    public Teacher findById(int id) {
        String sql = """
                SELECT id, name, experience_years
                FROM teacher
                WHERE id = ?
                """;

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapTeacher(resultSet);
                }

                return null;
            }

        } catch (SQLException e) {
            LOGGER.error("Failed to find teacher by ID", e);
            throw new RepositoryException("Failed to find teacher by ID", e);
        }
    }

    @Override
    public Teacher findByName(String name) {
        String sql = """
                SELECT id, name, experience_years
                FROM teacher
                WHERE name = ?
                ORDER BY id
                LIMIT 1
                """;

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapTeacher(resultSet);
                }

                return null;
            }

        } catch (SQLException e) {
            LOGGER.error("Failed to find teacher by name", e);
            throw new RepositoryException("Failed to find teacher by name", e);
        }
    }

    @Override
    public List<Teacher> findAll() {
        String sql = """
                SELECT id, name, experience_years
                FROM teacher
                ORDER BY id
                """;

        List<Teacher> teachers = new ArrayList<>();

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                teachers.add(mapTeacher(resultSet));
            }

            return teachers;

        } catch (SQLException e) {
            LOGGER.error("Failed to find all teachers", e);
            throw new RepositoryException("Failed to find all teachers", e);
        }
    }

    @Override
    public boolean update(Teacher teacher) {
        String sql = """
                UPDATE teacher
                SET name = ?, experience_years = ?
                WHERE id = ?
                """;

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, teacher.getName());
            statement.setInt(2, teacher.getExperienceYears());
            statement.setInt(3, teacher.getId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            LOGGER.error("Failed to update teacher", e);
            throw new RepositoryException("Failed to update teacher", e);
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = """
                DELETE FROM teacher
                WHERE id = ?
                """;

        try (Connection connection = dataSource.getConnection(); PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.executeUpdate();

        } catch (SQLException e) {
            LOGGER.error("Failed to delete teacher", e);
            throw new RepositoryException("Failed to delete teacher", e);
        }
    }

    private Teacher mapTeacher(ResultSet resultSet) throws SQLException {
        return new Teacher(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getInt("experience_years"));
    }
}
