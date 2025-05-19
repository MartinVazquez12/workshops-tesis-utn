package com.ps.workshops.dtos.NoticesDtos;

import com.ps.workshops.entities.Workshop;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;


@Data
public class PostNoticeDto {
    private Long workshopId;
    private String title;
    private String message;
    //private MultipartFile image;
    private String rol;
}
