package com.example.university.controller;

import com.example.university.dto.CourseCreateDto;
import com.example.university.dto.CourseResponseDto;
import com.example.university.entity.Course;
import com.example.university.entity.Lesson;
import com.example.university.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }


    private CourseResponseDto convertToDto(Course course) {
        List<CourseResponseDto.LessonDto> lessonDtos = course.getLessons().stream()
                .map(lesson -> new CourseResponseDto.LessonDto(
                        lesson.getId(),
                        lesson.getTopic(),
                        lesson.getDuration()
                ))
                .collect(Collectors.toList());

        return new CourseResponseDto(
                course.getId(),
                course.getTitle(),
                course.getCredits(),
                lessonDtos,
                course.getStudents().size()
        );
    }


    @PostMapping
    public ResponseEntity<CourseResponseDto> createCourseWithLessons(@Valid @RequestBody CourseCreateDto dto) {
        Course course = courseService.createCourseWithLessons(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(course));
    }


    @PostMapping("/{courseId}/lessons")
    public ResponseEntity<CourseResponseDto> addLessonToCourse(
            @PathVariable Long courseId,
            @RequestBody Lesson lesson) {
        Course course = courseService.addLessonToCourse(courseId, lesson);
        return ResponseEntity.ok(convertToDto(course));
    }


    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseWithLessons(id);
        return ResponseEntity.ok(convertToDto(course));
    }


    @GetMapping
    public ResponseEntity<List<CourseResponseDto>> getAllCourses() {
        List<CourseResponseDto> courses = courseService.getAllCourses().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(courses);
    }


    @GetMapping("/{id}/students")
    public ResponseEntity<Course> getCourseWithStudents(@PathVariable Long id) {
        Course course = courseService.getCourseWithStudents(id);
        return ResponseEntity.ok(course);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}