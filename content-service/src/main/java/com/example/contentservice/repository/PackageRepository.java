package com.example.contentservice.repository;

import com.example.contentservice.model.CoursePackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PackageRepository extends JpaRepository<CoursePackage, Long> {

    List<CoursePackage> findByIsActive(boolean isActive);
}
