package com.example.contentservice.controller;

import com.example.contentservice.dto.*;
import com.example.contentservice.model.*;
import com.example.contentservice.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CourseController {

    @Autowired
    private ContentService contentService;

    @PostMapping
    public ResponseEntity<?> createCourse(@Valid @RequestBody CourseRequest request) {
        try {
            Course course = contentService.createCourse(request);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable Long courseId,
                                         @Valid @RequestBody CourseRequest request) {
        try {
            Course course = contentService.updateCourse(courseId, request);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{courseId}/publish")
    public ResponseEntity<?> publishCourse(@PathVariable Long courseId) {
        try {
            Course course = contentService.publishCourse(courseId);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<?> getCourse(@PathVariable Long courseId) {
        try {
            Course course = contentService.getCourse(courseId);
            return ResponseEntity.ok(course);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllPublishedCourses() {
        List<Course> courses = contentService.getAllPublishedCourses();
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/creator/{creatorId}")
    public ResponseEntity<List<Course>> getCreatorCourses(@PathVariable Long creatorId) {
        List<Course> courses = contentService.getCreatorCourses(creatorId);
        return ResponseEntity.ok(courses);
    }

    @PostMapping("/modules")
    public ResponseEntity<?> addModule(@Valid @RequestBody ModuleRequest request) {
        try {
            com.example.contentservice.model.Module module = contentService.addModuleToCourse(request);
            return ResponseEntity.ok(module);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{courseId}/modules")
    public ResponseEntity<List<com.example.contentservice.model.Module>> getCourseModules(@PathVariable Long courseId) {
        List<com.example.contentservice.model.Module> modules = contentService.getCourseModules(courseId);
        return ResponseEntity.ok(modules);
    }

    @PostMapping("/lessons")
    public ResponseEntity<?> addLesson(@Valid @RequestBody LessonRequest request) {
        try {
            Lesson lesson = contentService.addLessonToModule(request);
            return ResponseEntity.ok(lesson);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/modules/{moduleId}/lessons")
    public ResponseEntity<List<Lesson>> getModuleLessons(@PathVariable Long moduleId) {
        List<Lesson> lessons = contentService.getModuleLessons(moduleId);
        return ResponseEntity.ok(lessons);
    }
}
