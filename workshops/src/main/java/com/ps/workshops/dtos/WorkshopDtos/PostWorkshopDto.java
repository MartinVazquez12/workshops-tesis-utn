package com.ps.workshops.dtos.WorkshopDtos;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;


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
    private Double price;
    private Long workshopType;
    private List<AvailabilityDto> availabilities;
    //private MultipartFile logo;
}

