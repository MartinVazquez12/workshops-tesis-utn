package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PostWorkshopDto {
    private String name;
    private String description;
    private Integer maxCapacity;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long createdByEmployeeId; //Se trae del authservice
    private String logo; // path or URL to image
    private String cvuCbu; // Optional - for payment
    private Long workshopType;
    private List<AvailabilityDto> availabilities;
}
