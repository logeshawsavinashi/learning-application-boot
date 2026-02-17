package com.example.contentservice.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class LessonRequest {

    @NotBlank
    private String title;

    private String content;

    @NotNull
    private Long moduleId;

    @NotNull
    private String contentType;

    private String videoUrl;

    private String articleUrl;

    private Integer durationMinutes;

    private Integer orderIndex;
}
