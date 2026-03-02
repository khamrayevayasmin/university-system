package com.example.university.service;

import com.example.university.dto.CourseCreateDto;
import com.example.university.entity.Course;
import com.example.university.entity.Lesson;
import com.example.university.exception.ResourceNotFoundException;
import com.example.university.repository.CourseRepository;
import com.example.university.repository.LessonRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final LessonRepository lessonRepository;

    public CourseService(CourseRepository courseRepository,
                         LessonRepository lessonRepository) {
        this.courseRepository = courseRepository;
        this.lessonRepository = lessonRepository;
    }

    @Transactional
    public Course createCourseWithLessons(CourseCreateDto dto) {
        Course course = new Course();
        course.setTitle(dto.getTitle());
        course.setCredits(dto.getCredits());

        if (dto.getLessons() != null && !dto.getLessons().isEmpty()) {
            for (CourseCreateDto.LessonDto lessonDto : dto.getLessons()) {
                Lesson lesson = new Lesson();
                lesson.setTopic(lessonDto.getTopic());
                lesson.setDuration(lessonDto.getDuration());
                course.addLesson(lesson); // Используем helper метод
            }
        }

        return courseRepository.save(course);
    }

    @Transactional
    public Course addLessonToCourse(Long courseId, Lesson lesson) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        course.addLesson(lesson);
        return courseRepository.save(course);
    }

    public Course getCourseWithLessons(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseWithStudents(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    @Transactional
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }
}