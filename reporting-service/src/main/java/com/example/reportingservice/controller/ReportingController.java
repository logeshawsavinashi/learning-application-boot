package com.example.reportingservice.controller;

import com.example.reportingservice.dto.DashboardReport;
import com.example.reportingservice.service.ReportingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ReportingController {

    @Autowired
    private ReportingService reportingService;

    @GetMapping("/admin/dashboard")
    public ResponseEntity<DashboardReport> getAdminDashboard() {
        DashboardReport report = reportingService.getAdminDashboard();
        return ResponseEntity.ok(report);
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUserStats() {
        return ResponseEntity.ok(reportingService.getUserStats());
    }

    @GetMapping("/revenue")
    public ResponseEntity<?> getRevenueStats() {
        return ResponseEntity.ok(reportingService.getRevenueStats());
    }

    @GetMapping("/courses")
    public ResponseEntity<?> getCourseStats() {
        return ResponseEntity.ok(reportingService.getCourseStats());
    }

    @GetMapping("/content-creator/{creatorId}")
    public ResponseEntity<Map<String, Object>> getContentCreatorReport(@PathVariable Long creatorId) {
        Map<String, Object> report = reportingService.getContentCreatorReport(creatorId);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/learner/{learnerId}")
    public ResponseEntity<Map<String, Object>> getLearnerReport(@PathVariable Long learnerId) {
        Map<String, Object> report = reportingService.getLearnerReport(learnerId);
        return ResponseEntity.ok(report);
    }
}
