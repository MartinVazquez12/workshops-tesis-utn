package com.ps.workshops.dtos.VolunteerDtos;

import com.ps.workshops.entities.Workshop;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PostVolunteerDto {
    private Long workshopId;
    private String description;
}
