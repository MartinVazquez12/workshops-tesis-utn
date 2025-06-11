package com.ps.workshops.dtos.ReportsDtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class WxUReportDto {
    private String fullName;
    private String workshopName;
    private String status;
    private LocalDate enrollmentDate;
}
