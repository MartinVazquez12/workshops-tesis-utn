package com.ps.workshops.services.impl;

import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import com.ps.workshops.entities.WorkshopXUser;
import com.ps.workshops.services.WorkshopXUserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkshopXUserServiceImpl implements WorkshopXUserService {

    @Override
    public PostWxUDto createWorkshopXUser(PostWxUDto workshopXUser) {
        return null;
    }

    @Override
    public List<GetWorkshopDto> getAllWorkshopsXUser(Long userId) {
        return List.of();
    }

    @Override
    public List<UserDto> getAllUsersXWorkshop(Long workshopId) {
        return List.of();
    }

    @Override
    public void deleteWorkshopXUser(Long userId) {

    }
}
