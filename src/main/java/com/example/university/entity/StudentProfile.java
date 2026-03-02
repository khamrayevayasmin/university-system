package com.example.university.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String address;
    private String phone;
    private LocalDate birthDate;


    @OneToOne
    @JoinColumn(name = "student_id", unique = true)
    @JsonIgnore
    private Student student;


    public StudentProfile() {}

    public StudentProfile(String address, String phone, LocalDate birthDate) {
        this.address = address;
        this.phone = phone;
        this.birthDate = birthDate;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) {
        this.student = student;
    }
}