package com.ps.workshops.dtos.VolunteerDtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class GetVxUDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String dni;
    private LocalDate birthDate;
    private LocalDateTime createdAt;
    private String phone;
    private String address;
    private String postulation;
    private String status;
    private Long vxuId;
}
