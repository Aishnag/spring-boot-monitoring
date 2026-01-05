package com.log.controller;

import com.log.entity.Student;
import com.log.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class StudentControllerStandaloneTest {

    private MockMvc mockMvc;
    private StudentService service;
    private StudentController controller;

    @BeforeEach
    void setup() {
        service = Mockito.mock(StudentService.class);
        controller = new StudentController(service);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldReturnAllStudents() throws Exception {

        List<Student> students = List.of(
                new Student(1L,"Aish","Nagare","aish@test.com","Java"),
                new Student(2L,"Riya","Patil","riya@test.com","Spring")
        );

        when(service.getAllStudents()).thenReturn(students);

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].firstName").value("Aish"));
    }

    @Test
    void shouldReturnStudentById() throws Exception {

        Student s = new Student(1L,"Aish","Nagare","aish@test.com","Java");

        when(service.getStudentById(1L)).thenReturn(s);

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("aish@test.com"));
    }

    @Test
    void shouldSaveStudent() throws Exception {

        Student input = new Student(null,"Aish","Nagare","aish@test.com","Java");
        Student saved = new Student(1L,"Aish","Nagare","aish@test.com","Java");

        when(service.saveStudent(input)).thenReturn(saved);

        String requestJson =
                """
                {
                  "firstName":"Aish",
                  "lastName":"Nagare",
                  "email":"aish@test.com",
                  "course":"Java"
                }
                """;

        mockMvc.perform(
                        post("/students")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(requestJson)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.firstName").value("Aish"));
    }
}
