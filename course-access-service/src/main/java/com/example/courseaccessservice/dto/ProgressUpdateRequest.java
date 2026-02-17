package com.example.courseaccessservice.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class ProgressUpdateRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long courseId;

    @NotNull
    private Long lessonId;

    private Integer videoProgressSeconds;

    private boolean completed;
}
