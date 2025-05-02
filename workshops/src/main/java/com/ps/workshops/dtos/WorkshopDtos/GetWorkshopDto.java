package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class GetWorkshopDto {
    private Long id;
    private String name;
    private String description;
    private Integer maxCapacity;
    private Integer enrolledCount; // Inscriptos
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean status; // active / inactive
    private Long createdByEmployeeId;
    private String logo; // path or URL to image
    private LocalDateTime createdAt;
    private LocalDateTime deactivatedAt;
    private String cvuCbu; // Optional - for payment
    private String workshopType;
    private List<AvailabilityDto> availabilities;
}
