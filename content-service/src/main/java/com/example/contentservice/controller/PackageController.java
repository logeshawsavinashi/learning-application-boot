package com.example.contentservice.controller;

import com.example.contentservice.dto.PackageRequest;
import com.example.contentservice.model.CoursePackage;
import com.example.contentservice.service.ContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin(origins = "*", maxAge = 3600)
public class PackageController {

    @Autowired
    private ContentService contentService;

    @PostMapping
    public ResponseEntity<?> createPackage(@Valid @RequestBody PackageRequest request) {
        try {
            CoursePackage coursePackage = contentService.createPackage(request);
            return ResponseEntity.ok(coursePackage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{packageId}/price")
    public ResponseEntity<?> updatePackagePrice(@PathVariable Long packageId,
                                               @RequestParam BigDecimal price) {
        try {
            CoursePackage coursePackage = contentService.updatePackagePrice(packageId, price);
            return ResponseEntity.ok(coursePackage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{packageId}/discount")
    public ResponseEntity<?> applyDiscount(@PathVariable Long packageId,
                                          @RequestParam BigDecimal discountPercentage) {
        try {
            CoursePackage coursePackage = contentService.applyPackageDiscount(packageId, discountPercentage);
            return ResponseEntity.ok(coursePackage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<CoursePackage>> getAllPackages() {
        List<CoursePackage> packages = contentService.getAllActivePackages();
        return ResponseEntity.ok(packages);
    }

    @GetMapping("/{packageId}")
    public ResponseEntity<?> getPackage(@PathVariable Long packageId) {
        try {
            CoursePackage coursePackage = contentService.getPackage(packageId);
            return ResponseEntity.ok(coursePackage);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
