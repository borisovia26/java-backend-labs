package controller;

import app.Main;
import entity.Teacher;
import service.TeacherService;
import service.TeacherNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import javax.sql.DataSource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(classes = Main.class)
@AutoConfigureMockMvc
class TeacherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TeacherService service;

    @MockitoBean
    private DataSource dataSource;

    @Test
    void findAllTest() throws Exception {
        when(service.findAll()).thenReturn(List.of(
                new Teacher(1, "Ivan", 7),
                new Teacher(2, "Alex", 12)
        ));

        mockMvc.perform(get("/teachers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Ivan"))
                .andExpect(jsonPath("$[1].name").value("Alex"));
    }

    @Test
    void findByIdTest() throws Exception {
        when(service.findById(1))
                .thenReturn(new Teacher(1, "Ivan", 7));

        mockMvc.perform(get("/teachers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Ivan"))
                .andExpect(jsonPath("$.experienceYears").value(7));
    }

    @Test
    void findByNameTest() throws Exception {
        when(service.findByName("Ivan"))
                .thenReturn(new Teacher(1, "Ivan", 7));

        mockMvc.perform(get("/teachers/search")
                        .param("name", "Ivan"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ivan"));
    }

    @Test
    void saveTest() throws Exception {
        when(service.save("Alex", 12))
                .thenReturn(7);

        mockMvc.perform(post("/teachers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Alex",
                                    "experienceYears": 12
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(7));

        verify(service).save("Alex", 12);
    }

    @Test
    void updateTest() throws Exception {
        mockMvc.perform(put("/teachers/7")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Alex Updated",
                                    "experienceYears": 15
                                }
                                """))
                .andExpect(status().isNoContent());

        ArgumentCaptor<Teacher> captor =
                ArgumentCaptor.forClass(Teacher.class);

        verify(service).update(captor.capture());

        Teacher teacher = captor.getValue();

        assertEquals(7, teacher.getId());
        assertEquals("Alex Updated", teacher.getName());
        assertEquals(15, teacher.getExperienceYears());
    }

    @Test
    void deleteTest() throws Exception {
        mockMvc.perform(delete("/teachers/7"))
                .andExpect(status().isNoContent());

        verify(service).deleteById(7);
    }

    @Test
    void notFoundTest() throws Exception {
        when(service.findById(999))
                .thenThrow(new TeacherNotFoundException(
                        "Teacher with id 999 not found"
                ));

        mockMvc.perform(get("/teachers/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error")
                        .value("Teacher with id 999 not found"));
    }
}