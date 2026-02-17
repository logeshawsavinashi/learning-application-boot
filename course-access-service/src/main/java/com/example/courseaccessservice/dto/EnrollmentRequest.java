package com.example.courseaccessservice.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class EnrollmentRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long courseId;
}
