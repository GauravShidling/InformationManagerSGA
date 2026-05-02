package com.example.InformationManagerSGA.service;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.repository.CourseRepository;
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
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void createCourse_shouldSaveCourse() {
        Course course = new Course();
        course.setTitle("Physics");
        course.setDescription("Mechanics");

        when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Course saved = courseService.createCourse(course);
        assertEquals("Physics", saved.getTitle());
    }

    @Test
    void updateCourse_shouldUpdateValues() {
        Course existing = new Course();
        existing.setId(1L);
        existing.setTitle("Old");
        existing.setDescription("Old Desc");

        Course updated = new Course();
        updated.setTitle("New");
        updated.setDescription("New Desc");

        when(courseRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Course result = courseService.updateCourse(1L, updated);
        assertEquals("New", result.getTitle());
        assertEquals("New Desc", result.getDescription());
    }

    @Test
    void getCourseById_shouldThrowWhenMissing() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> courseService.getCourseById(99L));
    }

    @Test
    void getCoursesForStudent_shouldDelegateToRepository() {
        Course course = new Course();
        course.setId(5L);
        when(courseRepository.findCoursesByStudentId(1L)).thenReturn(List.of(course));

        List<Course> result = courseService.getCoursesForStudent(1L);
        assertEquals(1, result.size());
        assertEquals(5L, result.get(0).getId());
    }
}
