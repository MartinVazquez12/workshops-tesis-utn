package com.ps.workshops.dtos.NoticesDtos;

import com.ps.workshops.entities.Workshop;
import lombok.Data;


@Data
public class PostNoticeDto {
    private Long workshopId;
    private String title;
    private String message;
    private String image;
    private String rol;
}
