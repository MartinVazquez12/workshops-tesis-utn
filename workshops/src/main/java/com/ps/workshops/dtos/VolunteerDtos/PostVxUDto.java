package com.ps.workshops.dtos.VolunteerDtos;

import lombok.Data;

@Data
public class PostVxUDto {
    private Long id;
    private Long volunteerId;
    private Long userId;
    private String postulation;
}
