package com.example.contentservice.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class CourseRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long creatorId;

    private String creatorName;

    private String level;

    private String category;

    private String thumbnailUrl;

    private BigDecimal price;
}
