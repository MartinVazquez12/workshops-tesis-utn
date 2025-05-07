package com.ps.workshops.dtos.WorkshopDtos;

import lombok.Data;

@Data
public class GetWxUDto {
    private Long id;
    private Long userId;
    private Long workshopId;
}
