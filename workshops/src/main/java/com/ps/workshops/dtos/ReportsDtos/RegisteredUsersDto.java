package com.ps.workshops.dtos.ReportsDtos;

import lombok.Data;

@Data
public class RegisteredUsersDto {
    private Long registered;
    private Long totalUsers;
    private Double average;
}
