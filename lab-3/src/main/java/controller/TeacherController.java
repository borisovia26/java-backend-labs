package controller;

import entity.Teacher;
import service.TeacherService;
import service.TeacherNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    @GetMapping
    public List<Teacher> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Teacher findById(@PathVariable int id) {
        return service.findById(id);
    }

    @GetMapping("/search")
    public Teacher findByName(@RequestParam String name) {
        return service.findByName(name);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Integer> save(
            @RequestBody TeacherRequest request) {

        int id = service.save(
                request.name(),
                request.experienceYears()
        );

        return Map.of("id", id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(
            @PathVariable int id,
            @RequestBody TeacherRequest request) {

        Teacher teacher = new Teacher(
                id,
                request.name(),
                request.experienceYears()
        );

        service.update(teacher);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        service.deleteById(id);
    }

    @ExceptionHandler(TeacherNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(
            TeacherNotFoundException e) {

        return Map.of("error", e.getMessage());
    }

    public record TeacherRequest(
            String name,
            int experienceYears
    ) {
    }
}