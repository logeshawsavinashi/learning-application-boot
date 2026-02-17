package com.example.contentservice.repository;

import com.example.contentservice.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCreatorId(Long creatorId);

    List<Course> findByIsPublished(boolean isPublished);

    List<Course> findByCategory(String category);
}
