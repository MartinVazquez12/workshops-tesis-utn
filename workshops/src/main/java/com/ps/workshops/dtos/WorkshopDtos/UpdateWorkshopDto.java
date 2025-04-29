package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateWorkshopDto {
    private Long id;
    private String name;
    private String description;
    private Integer maxCapacity;
    private LocalDate endDate;
    private String logo; // path or URL to image
    private String cvuCbu; // Optional - for payment
}
