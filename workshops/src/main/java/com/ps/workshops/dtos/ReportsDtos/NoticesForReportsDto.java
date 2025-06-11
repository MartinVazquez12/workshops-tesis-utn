package com.ps.workshops.dtos.ReportsDtos;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NoticesForReportsDto {
    private String workshopName;
    private String title;
    private boolean active;
    private LocalDateTime createdAt;
}
