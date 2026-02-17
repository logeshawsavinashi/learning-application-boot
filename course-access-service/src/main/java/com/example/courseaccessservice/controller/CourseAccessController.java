package com.example.courseaccessservice.controller;

import com.example.courseaccessservice.dto.EnrollmentRequest;
import com.example.courseaccessservice.dto.ProgressUpdateRequest;
import com.example.courseaccessservice.model.Enrollment;
import com.example.courseaccessservice.model.LessonProgress;
import com.example.courseaccessservice.service.CourseAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/access")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CourseAccessController {

    @Autowired
    private CourseAccessService courseAccessService;

    @PostMapping("/enroll")
    public ResponseEntity<?> enrollUser(@Valid @RequestBody EnrollmentRequest request) {
        try {
            Enrollment enrollment = courseAccessService.enrollUser(request);
            return ResponseEntity.ok(enrollment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/check/{userId}/{courseId}")
    public ResponseEntity<?> checkAccess(@PathVariable Long userId, @PathVariable Long courseId) {
        boolean hasAccess = courseAccessService.hasAccess(userId, courseId);
        return ResponseEntity.ok(new AccessResponse(hasAccess));
    }

    @GetMapping("/enrollments/{userId}")
    public ResponseEntity<List<Enrollment>> getUserEnrollments(@PathVariable Long userId) {
        List<Enrollment> enrollments = courseAccessService.getUserEnrollments(userId);
        return ResponseEntity.ok(enrollments);
    }

    @PostMapping("/progress")
    public ResponseEntity<?> updateProgress(@Valid @RequestBody ProgressUpdateRequest request) {
        try {
            LessonProgress progress = courseAccessService.updateProgress(request);
            return ResponseEntity.ok(progress);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/progress/{userId}/{courseId}")
    public ResponseEntity<List<LessonProgress>> getCourseProgress(@PathVariable Long userId,
                                                                   @PathVariable Long courseId) {
        List<LessonProgress> progress = courseAccessService.getCourseProgress(userId, courseId);
        return ResponseEntity.ok(progress);
    }

    // Helper class for access response
    static class AccessResponse {
        public boolean hasAccess;

        public AccessResponse(boolean hasAccess) {
            this.hasAccess = hasAccess;
        }

        public boolean isHasAccess() {
            return hasAccess;
        }
    }
}
