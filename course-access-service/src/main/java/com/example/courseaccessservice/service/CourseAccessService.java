package com.example.courseaccessservice.service;

import com.example.courseaccessservice.dto.EnrollmentRequest;
import com.example.courseaccessservice.dto.ProgressUpdateRequest;
import com.example.courseaccessservice.model.Enrollment;
import com.example.courseaccessservice.model.LessonProgress;
import com.example.courseaccessservice.repository.EnrollmentRepository;
import com.example.courseaccessservice.repository.LessonProgressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseAccessService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private LessonProgressRepository lessonProgressRepository;

    @Transactional
    public Enrollment enrollUser(EnrollmentRequest request) {
        // Check if already enrolled
        var existingEnrollment = enrollmentRepository
                .findByUserIdAndCourseId(request.getUserId(), request.getCourseId());

        if (existingEnrollment.isPresent()) {
            return existingEnrollment.get();
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setUserId(request.getUserId());
        enrollment.setCourseId(request.getCourseId());
        enrollment.setEnrolledAt(LocalDateTime.now());
        // Set expiration to 1 year from enrollment
        enrollment.setExpiresAt(LocalDateTime.now().plusYears(1));

        return enrollmentRepository.save(enrollment);
    }

    public boolean hasAccess(Long userId, Long courseId) {
        var enrollment = enrollmentRepository.findByUserIdAndCourseId(userId, courseId);

        if (enrollment.isEmpty()) {
            return false;
        }

        Enrollment enroll = enrollment.get();
        return enroll.isActive() &&
               (enroll.getExpiresAt() == null || enroll.getExpiresAt().isAfter(LocalDateTime.now()));
    }

    public List<Enrollment> getUserEnrollments(Long userId) {
        return enrollmentRepository.findByUserIdAndIsActive(userId, true);
    }

    @Transactional
    public LessonProgress updateProgress(ProgressUpdateRequest request) {
        var existingProgress = lessonProgressRepository
                .findByUserIdAndLessonId(request.getUserId(), request.getLessonId());

        LessonProgress progress;
        if (existingProgress.isPresent()) {
            progress = existingProgress.get();
        } else {
            progress = new LessonProgress();
            progress.setUserId(request.getUserId());
            progress.setCourseId(request.getCourseId());
            progress.setLessonId(request.getLessonId());
        }

        if (request.getVideoProgressSeconds() != null) {
            progress.setVideoProgressSeconds(request.getVideoProgressSeconds());
        }

        if (request.isCompleted()) {
            progress.setCompleted(true);
            progress.setCompletedAt(LocalDateTime.now());
        }

        progress = lessonProgressRepository.save(progress);

        // Update overall course progress
        updateCourseProgress(request.getUserId(), request.getCourseId());

        return progress;
    }

    public List<LessonProgress> getCourseProgress(Long userId, Long courseId) {
        return lessonProgressRepository.findByUserIdAndCourseId(userId, courseId);
    }

    @Transactional
    protected void updateCourseProgress(Long userId, Long courseId) {
        var enrollment = enrollmentRepository.findByUserIdAndCourseId(userId, courseId);

        if (enrollment.isEmpty()) {
            return;
        }

        List<LessonProgress> progressList = lessonProgressRepository
                .findByUserIdAndCourseId(userId, courseId);

        if (progressList.isEmpty()) {
            return;
        }

        long completedCount = progressList.stream().filter(LessonProgress::isCompleted).count();
        int progressPercentage = (int) ((completedCount * 100) / progressList.size());

        Enrollment enroll = enrollment.get();
        enroll.setProgressPercentage(progressPercentage);
        enrollmentRepository.save(enroll);
    }
}
