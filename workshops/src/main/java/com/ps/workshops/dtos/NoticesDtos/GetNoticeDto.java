package com.ps.workshops.dtos.NoticesDtos;

import com.ps.workshops.entities.Workshop;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GetNoticeDto {
    private Long id;
    private Long workshopId;
    private String title;
    private String message;
    private String rol;
    private boolean active;
    private String image;
    private LocalDateTime createdAt;
    private LocalDateTime deactivatedAt;
}
