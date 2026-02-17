package com.example.reportingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserStats {
    private long totalUsers;
    private long contentCreators;
    private long learners;
    private long activeUsers;
    private long blockedUsers;
}
