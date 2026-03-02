package com.example.university.dto;

import java.util.List;

public class CourseResponseDto {
    private Long id;
    private String title;
    private Integer credits;
    private List<LessonDto> lessons;
    private Integer studentCount;

    public static class LessonDto {
        private Long id;
        private String topic;
        private Integer duration;

        public LessonDto() {}

        public LessonDto(Long id, String topic, Integer duration) {
            this.id = id;
            this.topic = topic;
            this.duration = duration;
        }


        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTopic() { return topic; }
        public void setTopic(String topic) { this.topic = topic; }

        public Integer getDuration() { return duration; }
        public void setDuration(Integer duration) { this.duration = duration; }
    }


    public CourseResponseDto() {}

    public CourseResponseDto(Long id, String title, Integer credits,
                             List<LessonDto> lessons, Integer studentCount) {
        this.id = id;
        this.title = title;
        this.credits = credits;
        this.lessons = lessons;
        this.studentCount = studentCount;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public List<LessonDto> getLessons() { return lessons; }
    public void setLessons(List<LessonDto> lessons) { this.lessons = lessons; }

    public Integer getStudentCount() { return studentCount; }
    public void setStudentCount(Integer studentCount) { this.studentCount = studentCount; }
}