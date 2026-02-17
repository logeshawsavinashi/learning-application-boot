package com.example.reportingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardReport {
    private UserStats userStats;
    private RevenueStats revenueStats;
    private CourseStats courseStats;
}
