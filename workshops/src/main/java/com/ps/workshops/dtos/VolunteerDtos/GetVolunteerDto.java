package com.ps.workshops.dtos.VolunteerDtos;

import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.entities.Workshop;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GetVolunteerDto {
    private Long id;
    private GetWorkshopDto workshop;
    private String description;
    private String status; // created / finished
    private LocalDateTime createdAt;
    private LocalDateTime deactivatedAt;
}
