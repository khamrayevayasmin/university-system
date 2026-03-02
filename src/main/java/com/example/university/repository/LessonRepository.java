package com.example.university.repository;

import com.example.university.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByCourseId(Long courseId);

    List<Lesson> findByDurationGreaterThan(Integer duration);

    List<Lesson> findByTopicContainingIgnoreCase(String topic);

    @Query("SELECT l FROM Lesson l JOIN FETCH l.course WHERE l.course.id = :courseId")
    List<Lesson> findLessonsWithCourseDetails(@Param("courseId") Long courseId);
}