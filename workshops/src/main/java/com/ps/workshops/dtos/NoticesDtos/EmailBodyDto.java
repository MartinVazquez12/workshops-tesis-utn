package com.ps.workshops.dtos.NoticesDtos;

import lombok.Data;

@Data
public class EmailBodyDto {
    private Long id;
    private String subject;
    private String text;
    private String type;
}
