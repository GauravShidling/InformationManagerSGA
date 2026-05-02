package com.example.InformationManagerSGA;

import com.example.InformationManagerSGA.entity.Course;
import com.example.InformationManagerSGA.entity.Student;
import com.example.InformationManagerSGA.repository.CourseRepository;
import com.example.InformationManagerSGA.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class InformationManagerSgaApplication {

	public static void main(String[] args) {
		SpringApplication.run(InformationManagerSgaApplication.class, args);
	}

	@Bean
	CommandLineRunner seedData(StudentRepository studentRepository, CourseRepository courseRepository) {
		return args -> {
			if (studentRepository.count() > 0 || courseRepository.count() > 0) {
				return;
			}

			List<Course> courses = new ArrayList<>();
			for (int i = 1; i <= 10; i++) {
				Course course = new Course();
				course.setTitle("Course " + i);
				course.setDescription("Description for course " + i);
				courses.add(courseRepository.save(course));
			}

			for (int i = 1; i <= 10; i++) {
				Student student = new Student();
				student.setName("Student " + i);
				student.setEmail("student" + i + "@mail.com");
				student.addCourse(courses.get((i - 1) % 10));
				student.addCourse(courses.get(i % 10));
				studentRepository.save(student);
			}
		};
	}
}
