package service;

import entity.Teacher;

import java.util.List;

public interface TeacherService {

    int save(String name, int experienceYears);

    Teacher findById(int id);

    Teacher findByName(String name);

    List<Teacher> findAll();

    void update(Teacher teacher);

    void deleteById(int id);
}