package com.example.InformationManagerSGA.repository;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void findAllWithCourses_shouldFetchStudentCourseRelationships() {
        Course course = new Course();
        course.setTitle("Algorithms");
        course.setDescription("Algorithm Design");
        course = courseRepository.save(course);

        Student student = new Student();
        student.setName("Repository User");
        student.setEmail("repo@mail.com");
        student.addCourse(course);
        studentRepository.save(student);

        List<Student> students = studentRepository.findAllWithCourses();
        assertFalse(students.isEmpty());
        assertTrue(students.stream().anyMatch(s -> "repo@mail.com".equals(s.getEmail())));
    }
}
