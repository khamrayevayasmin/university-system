package com.example.university.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class CourseCreateDto {

    @NotBlank(message = "Course title is required")
    private String title;

    @Min(value = 1, message = "Credits must be at least 1")
    private Integer credits;

    private List<LessonDto> lessons;

    public static class LessonDto {
        private String topic;
        private Integer duration;


        public String getTopic() { return topic; }
        public void setTopic(String topic) { this.topic = topic; }

        public Integer getDuration() { return duration; }
        public void setDuration(Integer duration) { this.duration = duration; }
    }


    public CourseCreateDto() {}


    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }

    public List<LessonDto> getLessons() { return lessons; }
    public void setLessons(List<LessonDto> lessons) { this.lessons = lessons; }
}