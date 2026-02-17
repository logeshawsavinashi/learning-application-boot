package com.example.contentservice.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Set;

@Data
public class PackageRequest {

    @NotBlank
    private String name;

    private String description;

    private Set<Long> courseIds;

    private BigDecimal price;

    private BigDecimal discountPercentage;

    private Long createdBy;
}
