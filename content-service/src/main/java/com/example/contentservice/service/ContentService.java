package com.example.contentservice.service;

import com.example.contentservice.dto.*;
import com.example.contentservice.model.*;
import com.example.contentservice.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ContentService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private ModuleRepository moduleRepository;

    @Autowired
    private LessonRepository lessonRepository;

    @Autowired
    private PackageRepository packageRepository;

    @Transactional
    public Course createCourse(CourseRequest request) {
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setCreatorId(request.getCreatorId());
        course.setCreatorName(request.getCreatorName());
        course.setLevel(request.getLevel() != null ? CourseLevel.valueOf(request.getLevel()) : null);
        course.setCategory(request.getCategory());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setPrice(request.getPrice());

        return courseRepository.save(course);
    }

    @Transactional
    public Course updateCourse(Long courseId, CourseRequest request) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(request.getTitle());
        course.setDescription(request.getDescription());
        course.setLevel(request.getLevel() != null ? CourseLevel.valueOf(request.getLevel()) : null);
        course.setCategory(request.getCategory());
        course.setThumbnailUrl(request.getThumbnailUrl());
        course.setPrice(request.getPrice());

        return courseRepository.save(course);
    }

    @Transactional
    public Course publishCourse(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setPublished(true);
        return courseRepository.save(course);
    }

    public Course getCourse(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public List<Course> getAllPublishedCourses() {
        return courseRepository.findByIsPublished(true);
    }

    public List<Course> getCreatorCourses(Long creatorId) {
        return courseRepository.findByCreatorId(creatorId);
    }

    @Transactional
    public com.example.contentservice.model.Module addModuleToCourse(ModuleRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        com.example.contentservice.model.Module module = new com.example.contentservice.model.Module();
        module.setTitle(request.getTitle());
        module.setDescription(request.getDescription());
        module.setOrderIndex(request.getOrderIndex());
        module.setCourse(course);

        return moduleRepository.save(module);
    }

    public List<com.example.contentservice.model.Module> getCourseModules(Long courseId) {
        return moduleRepository.findByCourseId(courseId);
    }

    @Transactional
    public Lesson addLessonToModule(LessonRequest request) {
        com.example.contentservice.model.Module module = moduleRepository.findById(request.getModuleId())
                .orElseThrow(() -> new RuntimeException("Module not found"));

        Lesson lesson = new Lesson();
        lesson.setTitle(request.getTitle());
        lesson.setContent(request.getContent());
        lesson.setContentType(ContentType.valueOf(request.getContentType()));
        lesson.setVideoUrl(request.getVideoUrl());
        lesson.setArticleUrl(request.getArticleUrl());
        lesson.setDurationMinutes(request.getDurationMinutes());
        lesson.setOrderIndex(request.getOrderIndex());
        lesson.setModule(module);

        return lessonRepository.save(lesson);
    }

    public List<Lesson> getModuleLessons(Long moduleId) {
        return lessonRepository.findByModuleId(moduleId);
    }

    @Transactional
    public CoursePackage createPackage(PackageRequest request) {
        CoursePackage coursePackage = new CoursePackage();
        coursePackage.setName(request.getName());
        coursePackage.setDescription(request.getDescription());
        coursePackage.setCourseIds(request.getCourseIds());
        coursePackage.setPrice(request.getPrice());
        coursePackage.setDiscountPercentage(request.getDiscountPercentage());
        coursePackage.setCreatedBy(request.getCreatedBy());

        return packageRepository.save(coursePackage);
    }

    @Transactional
    public CoursePackage updatePackagePrice(Long packageId, java.math.BigDecimal price) {
        CoursePackage coursePackage = packageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));
        coursePackage.setPrice(price);
        return packageRepository.save(coursePackage);
    }

    @Transactional
    public CoursePackage applyPackageDiscount(Long packageId, java.math.BigDecimal discountPercentage) {
        CoursePackage coursePackage = packageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));
        coursePackage.setDiscountPercentage(discountPercentage);
        return packageRepository.save(coursePackage);
    }

    public List<CoursePackage> getAllActivePackages() {
        return packageRepository.findByIsActive(true);
    }

    public CoursePackage getPackage(Long packageId) {
        return packageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("Package not found"));
    }
}
