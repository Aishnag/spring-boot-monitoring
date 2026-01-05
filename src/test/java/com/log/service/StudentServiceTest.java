package com.log.service;

import com.log.entity.Student;
import com.log.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setStudentId(1L);
        student.setFirstName("John");
        student.setLastName("Doe");
        student.setCourse("Math");
        student.setEmail("john@example.com");
    }

    @Test
    void getAllStudents() {
        List<Student> students = Arrays.asList(student);
        Mockito.when(studentRepository.findAll()).thenReturn(students);
        List<Student> result = studentService.getAllStudents();
        assertEquals(1, result.size());
        verify(studentRepository, times(1)).findAll();
    }

    @Test
    void getStudentById() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        Student result = studentService.getStudentById(1L);
        assertEquals("Math", result.getCourse());
        verify(studentRepository, times(1)).findById(1L);
    }

    @Test
    void saveStudent() {
        when(studentRepository.save(student)).thenReturn(student);
        Student result = studentService.saveStudent(student);
        assertEquals("John", result.getFirstName());
        verify(studentRepository, times(1)).save(student);
    }
}