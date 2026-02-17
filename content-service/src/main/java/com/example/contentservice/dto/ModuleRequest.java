package com.example.contentservice.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ModuleRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long courseId;

    private Integer orderIndex;
}
