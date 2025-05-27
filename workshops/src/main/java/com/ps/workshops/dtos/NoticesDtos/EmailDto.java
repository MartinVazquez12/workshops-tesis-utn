package com.ps.workshops.dtos.NoticesDtos;

import lombok.Data;

@Data
public class EmailDto {
    private Long userId;
    private String typeOfEmail;
}
