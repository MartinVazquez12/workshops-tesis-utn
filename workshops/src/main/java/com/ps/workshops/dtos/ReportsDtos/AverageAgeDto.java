package com.ps.workshops.dtos.ReportsDtos;

import lombok.Data;

import java.util.List;

@Data
public class AverageAgeDto {
    List<UserAgeDto> allUsers;
    Double averageAge;

}
