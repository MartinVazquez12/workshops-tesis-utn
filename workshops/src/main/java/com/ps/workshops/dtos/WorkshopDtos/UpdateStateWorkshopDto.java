package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

@Data
public class UpdateStateWorkshopDto {
    private Long workshopId;
    private String status;
}
