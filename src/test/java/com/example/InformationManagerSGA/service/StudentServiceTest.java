package com.example.InformationManagerSGA.service;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.entity.Student;
import com.example.InformationManagerSGA.repository.CourseRepository;
import com.example.InformationManagerSGA.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        student = new Student();
        student.setId(1L);
        student.setName("Test Student");
        student.setEmail("test@mail.com");

        course = new Course();
        course.setId(2L);
        course.setTitle("Math");
        course.setDescription("Math Basics");
    }

    @Test
    void createStudent_shouldAssignCoursesAndSave() {
        when(courseRepository.findById(2L)).thenReturn(Optional.of(course));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student saved = studentService.createStudent(student, List.of(2L));

        assertEquals("Test Student", saved.getName());
        assertEquals(1, saved.getCourses().size());
    }

    @Test
    void updateStudent_shouldUpdateFieldsAndCourses() {
        Student existing = new Student();
        existing.setId(1L);
        existing.setName("Old");
        existing.setEmail("old@mail.com");

        Student updated = new Student();
        updated.setName("Updated");
        updated.setEmail("updated@mail.com");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(courseRepository.findById(2L)).thenReturn(Optional.of(course));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Student result = studentService.updateStudent(1L, updated, List.of(2L));

        assertEquals("Updated", result.getName());
        assertEquals("updated@mail.com", result.getEmail());
        assertEquals(1, result.getCourses().size());
    }

    @Test
    void getStudentById_shouldThrowWhenMissing() {
        when(studentRepository.findById(100L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> studentService.getStudentById(100L));
    }
}
