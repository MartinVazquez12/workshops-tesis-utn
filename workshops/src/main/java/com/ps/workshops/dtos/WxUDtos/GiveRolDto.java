package com.ps.workshops.dtos.WxUDtos;

import lombok.Data;

import java.util.List;

@Data
public class GiveRolDto {
    private String user;
    private List<String> role;
}
