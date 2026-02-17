package com.example.reportingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseStats {
    private long totalCourses;
    private long publishedCourses;
    private long totalEnrollments;
    private long activeEnrollments;
    private String mostPopularCourse;
}
