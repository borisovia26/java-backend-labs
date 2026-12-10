package service;

import entity.Teacher;
import repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository repository;

    public TeacherServiceImpl(TeacherRepository repository) {
        this.repository = repository;
    }

    @Override
    public int save(String name, int experienceYears) {
        Teacher teacher = new Teacher(0, name, experienceYears);
        return repository.save(teacher);
    }

    @Override
    public Teacher findById(int id) {
        Teacher teacher = repository.findById(id);

        if (teacher == null) {
            throw new TeacherNotFoundException(
                    "Teacher with id " + id + " not found"
            );
        }

        return teacher;
    }

    @Override
    public Teacher findByName(String name) {
        Teacher teacher = repository.findByName(name);

        if (teacher == null) {
            throw new TeacherNotFoundException(
                    "Teacher with name " + name + " not found"
            );
        }

        return teacher;
    }

    @Override
    public List<Teacher> findAll() {
        return repository.findAll();
    }

    @Override
    public void update(Teacher teacher) {
        if (!repository.update(teacher)) {
            throw new TeacherNotFoundException(
                    "Teacher with id " + teacher.getId() + " not found"
            );
        }
    }

    @Override
    public void deleteById(int id) {
        findById(id);
        repository.deleteById(id);
    }
}