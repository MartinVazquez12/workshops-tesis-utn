package com.ps.workshops.services;

import com.ps.workshops.dtos.WorkshopDtos.GetWorkshopDto;
import com.ps.workshops.dtos.WorkshopDtos.GetWxUDto;
import com.ps.workshops.dtos.WxUDtos.PostWxUDto;
import com.ps.workshops.dtos.WxUDtos.UserDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WorkshopXUserService {
    GetWxUDto createWorkshopXUser(PostWxUDto workshopXUser);
    List<GetWorkshopDto> getAllWorkshopsXUser(Long userId);//Todos los talleres de un usuario
    List<UserDto> getAllUsersXWorkshop(Long workshopId); //Todos los usuarios de un taller
    void deleteWorkshopXUser(Long userId); //Borrar las subs de un usuario
    void premiumWorkshopXUser(Long wxuId);
}
