package com.example.university.dto;

import java.time.LocalDate;
import java.util.Set;

public class StudentResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Integer age;
    private ProfileDto profile;
    private Set<CourseDto> courses;

    public static class ProfileDto {
        private Long id;
        private String address;
        private String phone;
        private LocalDate birthDate;

        public ProfileDto() {}

        public ProfileDto(Long id, String address, String phone, LocalDate birthDate) {
            this.id = id;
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
    }

    public static class CourseDto {
        private Long id;
        private String title;
        private Integer credits;

        public CourseDto() {}

        public CourseDto(Long id, String title, Integer credits) {
            this.id = id;
            this.title = title;
            this.credits = credits;
        }


        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public Integer getCredits() { return credits; }
        public void setCredits(Integer credits) { this.credits = credits; }
    }


    public StudentResponseDto() {}

    public StudentResponseDto(Long id, String firstName, String lastName,
                              String email, Integer age, ProfileDto profile,
                              Set<CourseDto> courses) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.profile = profile;
        this.courses = courses;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public ProfileDto getProfile() { return profile; }
    public void setProfile(ProfileDto profile) { this.profile = profile; }

    public Set<CourseDto> getCourses() { return courses; }
    public void setCourses(Set<CourseDto> courses) { this.courses = courses; }
}