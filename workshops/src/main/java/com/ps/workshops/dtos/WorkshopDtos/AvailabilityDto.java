package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

import java.time.LocalTime;

@Data
public class AvailabilityDto {
    private String dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
}
