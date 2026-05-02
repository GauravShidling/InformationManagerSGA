package com.example.InformationManagerSGA.service;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.entity.Student;
import com.example.InformationManagerSGA.repository.CourseRepository;
import com.example.InformationManagerSGA.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAllWithCourses();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    @Transactional
    public Student createStudent(Student student, List<Long> courseIds) {
        Set<Course> courses = resolveCourses(courseIds);
        student.setCourses(courses);
        return studentRepository.save(student);
    }

    @Transactional
    public Student updateStudent(Long id, Student updatedStudent, List<Long> courseIds) {
        Student existing = getStudentById(id);
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setCourses(resolveCourses(courseIds));
        return studentRepository.save(existing);
    }

    private Set<Course> resolveCourses(List<Long> courseIds) {
        Set<Course> courses = new HashSet<>();
        if (courseIds == null) {
            return courses;
        }
        for (Long courseId : courseIds) {
            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + courseId));
            courses.add(course);
        }
        return courses;
    }
}
