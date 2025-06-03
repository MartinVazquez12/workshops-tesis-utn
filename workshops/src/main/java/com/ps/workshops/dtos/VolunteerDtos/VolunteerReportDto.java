package com.ps.workshops.dtos.VolunteerDtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class VolunteerReportDto {
    private String fullName;
    private String workshopName;
    private LocalDate joinedDate;

}
