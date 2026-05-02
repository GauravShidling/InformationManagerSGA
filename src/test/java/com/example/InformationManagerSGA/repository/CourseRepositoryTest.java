package com.example.InformationManagerSGA.repository;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void findCoursesByStudentId_shouldReturnJoinedCourses() {
        Course course = new Course();
        course.setTitle("Databases");
        course.setDescription("SQL and Transactions");
        course = courseRepository.save(course);

        Student student = new Student();
        student.setName("Join Tester");
        student.setEmail("jointest@mail.com");
        student.addCourse(course);
        student = studentRepository.save(student);

        List<Course> courses = courseRepository.findCoursesByStudentId(student.getId());
        assertEquals(1, courses.size());
        assertEquals("Databases", courses.get(0).getTitle());
    }
}
