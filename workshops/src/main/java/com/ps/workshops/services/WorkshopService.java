package com.ps.workshops.services;

import com.ps.workshops.dtos.WorkshopDtos.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface WorkshopService {
    //TODO CREAR DTOS
    GetWorkshopDto createWorkshop(PostWorkshopDto postWorkshop);
    List<GetWorkshopDto> getWorkshops(Long id);
    GetWorkshopDto updateWorkshop(UpdateWorkshopDto workshop);
    GetWorkshopDto updateStatus(UpdateStateWorkshopDto workshop);
    TypeDto createWorkshopType(TypeDto workshopType);
    List<TypeDto> getWorkshopTypes(Long id);

}
