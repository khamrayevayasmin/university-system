package com.example.university.controller;

import com.example.university.dto.StudentCreateDto;
import com.example.university.dto.StudentResponseDto;
import com.example.university.entity.Student;
import com.example.university.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    private StudentResponseDto convertToDto(Student student) {
        StudentResponseDto dto = new StudentResponseDto();
        dto.setId(student.getId());
        dto.setFirstName(student.getFirstName());
        dto.setLastName(student.getLastName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());


        if (student.getProfile() != null) {
            StudentResponseDto.ProfileDto profileDto = new StudentResponseDto.ProfileDto();
            profileDto.setId(student.getProfile().getId());
            profileDto.setAddress(student.getProfile().getAddress());
            profileDto.setPhone(student.getProfile().getPhone());
            profileDto.setBirthDate(student.getProfile().getBirthDate());
            dto.setProfile(profileDto);
        }


        if (student.getCourses() != null && !student.getCourses().isEmpty()) {
            Set<StudentResponseDto.CourseDto> courseDtos = student.getCourses().stream()
                    .map(course -> {
                        StudentResponseDto.CourseDto courseDto = new StudentResponseDto.CourseDto();
                        courseDto.setId(course.getId());
                        courseDto.setTitle(course.getTitle());
                        courseDto.setCredits(course.getCredits());
                        return courseDto;
                    })
                    .collect(Collectors.toSet());
            dto.setCourses(courseDtos);
        }

        return dto;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@Valid @RequestBody StudentCreateDto dto) {
        Student student = studentService.createStudentWithProfile(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(student));
    }

    @PostMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentResponseDto> enrollStudentToCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        Student student = studentService.enrollStudentToCourse(studentId, courseId);
        return ResponseEntity.ok(convertToDto(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudentWithDetails(id);
        return ResponseEntity.ok(convertToDto(student));
    }


    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> getAllStudents() {
        List<StudentResponseDto> students = studentService.getAllStudents().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(students);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{studentId}/courses/{courseId}")
    public ResponseEntity<StudentResponseDto> removeStudentFromCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        Student student = studentService.removeStudentFromCourse(studentId, courseId);
        return ResponseEntity.ok(convertToDto(student));
    }
}