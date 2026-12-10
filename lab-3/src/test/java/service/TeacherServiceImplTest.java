package service;

import entity.Teacher;
import repository.TeacherRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TeacherServiceImplTest {

    private TeacherRepository repository;
    private TeacherService service;

    @BeforeEach
    void setUp() {
        repository = mock(TeacherRepository.class);
        service = new TeacherServiceImpl(repository);
    }

    @Test
    void saveTest() {
        when(repository.save(any(Teacher.class)))
                .thenReturn(1);

        int id = service.save("Ivan", 7);

        assertEquals(1, id);

        ArgumentCaptor<Teacher> captor =
                ArgumentCaptor.forClass(Teacher.class);

        verify(repository).save(captor.capture());

        Teacher saved = captor.getValue();

        assertEquals("Ivan", saved.getName());
        assertEquals(7, saved.getExperienceYears());
    }

    @Test
    void findByIdTest() {
        Teacher teacher = new Teacher(1, "Ivan", 7);

        when(repository.findById(1))
                .thenReturn(teacher);

        Teacher result = service.findById(1);

        assertEquals(1, result.getId());
        assertEquals("Ivan", result.getName());
        assertEquals(7, result.getExperienceYears());

        verify(repository).findById(1);
    }

    @Test
    void findByIdNotFoundTest() {
        when(repository.findById(999))
                .thenReturn(null);

        assertThrows(
                TeacherNotFoundException.class,
                () -> service.findById(999)
        );
    }

    @Test
    void findByNameTest() {
        Teacher teacher = new Teacher(1, "Ivan", 7);

        when(repository.findByName("Ivan"))
                .thenReturn(teacher);

        Teacher result = service.findByName("Ivan");

        assertEquals("Ivan", result.getName());

        verify(repository).findByName("Ivan");
    }

    @Test
    void findByNameNotFoundTest() {
        when(repository.findByName("Unknown"))
                .thenReturn(null);

        assertThrows(
                TeacherNotFoundException.class,
                () -> service.findByName("Unknown")
        );
    }

    @Test
    void findAllTest() {
        List<Teacher> teachers = List.of(
                new Teacher(1, "Ivan", 7),
                new Teacher(2, "Alex", 12)
        );

        when(repository.findAll())
                .thenReturn(teachers);

        List<Teacher> result = service.findAll();

        assertEquals(2, result.size());
        assertEquals("Ivan", result.get(0).getName());
        assertEquals("Alex", result.get(1).getName());

        verify(repository).findAll();
    }

    @Test
    void updateTest() {
        Teacher teacher = new Teacher(1, "Ivan Updated", 10);

        when(repository.update(teacher))
                .thenReturn(true);

        assertDoesNotThrow(() -> service.update(teacher));

        verify(repository).update(teacher);
    }

    @Test
    void updateNotFoundTest() {
        Teacher teacher = new Teacher(999, "Unknown", 5);

        when(repository.update(teacher))
                .thenReturn(false);

        assertThrows(
                TeacherNotFoundException.class,
                () -> service.update(teacher)
        );
    }

    @Test
    void deleteByIdTest() {
        Teacher teacher = new Teacher(1, "Ivan", 7);

        when(repository.findById(1))
                .thenReturn(teacher);

        service.deleteById(1);

        verify(repository).deleteById(1);
    }

    @Test
    void deleteByIdNotFoundTest() {
        when(repository.findById(999))
                .thenReturn(null);

        assertThrows(
                TeacherNotFoundException.class,
                () -> service.deleteById(999)
        );

        verify(repository, never()).deleteById(999);
    }

    @Test
    void findAllEmptyTest() {
        when(repository.findAll())
                .thenReturn(List.of());

        List<Teacher> result = service.findAll();

        assertTrue(result.isEmpty());

        verify(repository).findAll();
    }
}