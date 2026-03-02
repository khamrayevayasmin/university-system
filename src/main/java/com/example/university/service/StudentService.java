package com.example.university.service;

import com.example.university.dto.StudentCreateDto;
import com.example.university.entity.Course;
import com.example.university.entity.Student;
import com.example.university.entity.StudentProfile;
import com.example.university.exception.ResourceNotFoundException;
import com.example.university.repository.CourseRepository;
import com.example.university.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;


import org.springframework.stereotype.Service;


@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public Student createStudentWithProfile(StudentCreateDto dto) {
        if (studentRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Student with email " + dto.getEmail() + " already exists");
        }

        Student student = new Student();
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());

        StudentProfile profile = new StudentProfile();
        profile.setAddress(dto.getAddress());
        profile.setPhone(dto.getPhone());
        profile.setBirthDate(dto.getBirthDate());

        student.setProfile(profile); // Профиль сохранится автоматически из-за CascadeType.ALL

        return studentRepository.save(student);
    }

    @Transactional
    public Student enrollStudentToCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        student.addCourse(course);

        return studentRepository.save(student);
    }

    @Transactional
    public Student getStudentWithDetails(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    @Transactional
    public Student removeStudentFromCourse(Long studentId, Long courseId) {
        Student student = getStudentWithDetails(studentId);
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + courseId));

        student.removeCourse(course);
        return studentRepository.save(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student not found with id: " + id);
        }
        studentRepository.deleteById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}