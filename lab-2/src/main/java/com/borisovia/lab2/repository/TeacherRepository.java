package com.borisovia.lab2.repository;

import com.borisovia.lab2.entity.Teacher;
import java.util.List;

public interface TeacherRepository {

    int save(Teacher teacher);

    Teacher findById(int id);

    Teacher findByName(String name);

    List<Teacher> findAll();

    boolean update(Teacher teacher);

    void deleteById(int id);
}
